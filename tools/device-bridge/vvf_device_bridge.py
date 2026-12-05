#!/usr/bin/env python3
"""Collect a minimal, read-only Android device profile over authorized ADB."""

from __future__ import annotations

import argparse
import json
import re
import subprocess
import sys
from datetime import datetime, timezone
from pathlib import Path
from typing import Any, Sequence


PROPERTY_ALLOWLIST = (
    "ro.product.manufacturer",
    "ro.product.model",
    "ro.product.device",
    "ro.product.name",
    "ro.build.version.release",
    "ro.build.version.sdk",
    "ro.build.version.security_patch",
    "ro.build.type",
    "ro.build.tags",
)

FEATURE_PREFIX = "feature:"
SERIAL_PATTERN = re.compile(r"^[A-Za-z0-9._:-]+$")


class BridgeError(RuntimeError):
    """Raised when the ADB connection or a read-only query fails."""


def run_command(
    command: Sequence[str],
    *,
    timeout: int = 15,
    runner=subprocess.run,
) -> str:
    """Run an argument-vector command; never invoke a host shell."""
    try:
        completed = runner(
            list(command),
            capture_output=True,
            text=True,
            timeout=timeout,
            check=False,
        )
    except FileNotFoundError as exc:
        raise BridgeError(
            "ADB was not found. Install Android SDK Platform-Tools or pass --adb."
        ) from exc
    except subprocess.TimeoutExpired as exc:
        raise BridgeError(f"Command timed out: {command[0]}") from exc

    if completed.returncode != 0:
        detail = (completed.stderr or completed.stdout or "").strip()
        raise BridgeError(
            f"Command failed (exit {completed.returncode}): "
            f"{' '.join(command)}" + (f"\n{detail}" if detail else "")
        )
    return (completed.stdout or "").strip()


def list_devices(adb: str, runner=subprocess.run) -> list[dict[str, str]]:
    output = run_command([adb, "devices", "-l"], runner=runner)
    devices: list[dict[str, str]] = []
    for line in output.splitlines()[1:]:
        parts = line.split()
        if len(parts) >= 2:
            devices.append({"serial": parts[0], "state": parts[1]})
    return devices


def select_device(
    devices: list[dict[str, str]], requested_serial: str | None
) -> str:
    if requested_serial:
        if not SERIAL_PATTERN.fullmatch(requested_serial):
            raise BridgeError("The supplied ADB serial contains unsupported characters.")
        matches = [d for d in devices if d["serial"] == requested_serial]
        if not matches:
            raise BridgeError(f"ADB serial not found: {requested_serial}")
        selected = matches[0]
    else:
        if not devices:
            raise BridgeError(
                "No ADB device found. Check the USB data cable and run adb devices -l."
            )
        if len(devices) != 1:
            raise BridgeError(
                "Multiple ADB devices found. Re-run with --serial and the exact target serial."
            )
        selected = devices[0]

    if selected["state"] == "unauthorized":
        raise BridgeError(
            "The phone is not authorized. Unlock it and approve this PC's RSA prompt "
            "on the phone; do not bypass the prompt."
        )
    if selected["state"] != "device":
        raise BridgeError(
            f"ADB device state is '{selected['state']}', expected 'device'."
        )
    return selected["serial"]


def adb_shell(adb: str, serial: str, *read_only_args: str,
              runner=subprocess.run) -> str:
    """Execute only caller-supplied internal, allowlisted read operations."""
    return run_command(
        [adb, "-s", serial, "shell", *read_only_args],
        runner=runner,
    )


def collect_report(adb: str = "adb", serial: str | None = None,
                   runner=subprocess.run) -> dict[str, Any]:
    adb_version = run_command([adb, "version"], runner=runner)
    devices = list_devices(adb, runner=runner)
    selected_serial = select_device(devices, serial)

    properties: dict[str, str] = {}
    for key in PROPERTY_ALLOWLIST:
        properties[key] = adb_shell(
            adb, selected_serial, "getprop", key, runner=runner
        )

    display_size = adb_shell(adb, selected_serial, "wm", "size", runner=runner)
    display_density = adb_shell(adb, selected_serial, "wm", "density", runner=runner)
    feature_output = adb_shell(
        adb, selected_serial, "pm", "list", "features", runner=runner
    )
    features = sorted(
        line.strip()[len(FEATURE_PREFIX):]
        for line in feature_output.splitlines()
        if line.strip().startswith(FEATURE_PREFIX)
    )

    return {
        "schema_version": "1.0",
        "collected_at_utc": datetime.now(timezone.utc).isoformat(),
        "collection_mode": "usb_adb_read_only",
        "adb_version": adb_version,
        "device": {
            "adb_serial": selected_serial,
            "properties": properties,
            "display": {
                "wm_size": display_size,
                "wm_density": display_density,
            },
            "declared_features": features,
        },
        "privacy": {
            "installed_packages_collected": False,
            "personal_content_accessed": False,
            "device_modified": False,
            "notes": [
                "Only allowlisted read-only ADB queries were used.",
                "The report was generated on the host PC, not on the Android device.",
            ],
        },
    }


def main(argv: Sequence[str] | None = None) -> int:
    parser = argparse.ArgumentParser(
        description="Create a minimal read-only Virtual Vivo device profile over ADB."
    )
    parser.add_argument("--adb", default="adb", help="ADB executable path (default: adb)")
    parser.add_argument("--serial", help="Exact serial from adb devices -l")
    parser.add_argument(
        "--output",
        default="vvf-device-report.json",
        help="Output JSON path on this PC (default: ./vvf-device-report.json)",
    )
    args = parser.parse_args(argv)

    try:
        report = collect_report(adb=args.adb, serial=args.serial)
        output_path = Path(args.output)
        output_path.parent.mkdir(parents=True, exist_ok=True)
        output_path.write_text(
            json.dumps(report, indent=2, ensure_ascii=False) + "\n",
            encoding="utf-8",
        )
    except (BridgeError, OSError) as exc:
        print(f"VVF Device Bridge: {exc}", file=sys.stderr)
        return 1

    print("VVF Device Bridge: read-only collection complete.")
    print(f"Device: {report['device']['properties'].get('ro.product.manufacturer', '')} "
          f"{report['device']['properties'].get('ro.product.model', '')}".strip())
    print(f"Android API: {report['device']['properties'].get('ro.build.version.sdk', '')}")
    print(f"Report saved on this PC: {output_path.resolve()}")
    print("Phone modifications: none")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
