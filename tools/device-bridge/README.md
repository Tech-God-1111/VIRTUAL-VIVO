# VVF Device Bridge (USB / ADB)

VVF Device Bridge is a **PC-side, read-only** diagnostic tool. It connects to an explicitly authorized Android device over USB using Android Debug Bridge (ADB), reads a small allowlist of device properties, and writes a JSON report to the PC.

It does not install an app, root the phone, change settings, write files to the phone, enumerate installed apps, or access personal content.

## Requirements

- Windows 10/11, macOS or Linux
- Python 3.9+
- Android SDK Platform-Tools (`adb`) on PATH, or provide its path with `--adb`
- USB cable with data support
- USB debugging enabled by the device owner, with this computer explicitly authorized on the phone

## First run (Windows PowerShell)

1. Install Android SDK Platform-Tools if `adb` is not already available.
2. On the Vivo Y200e, enable Developer options by tapping **Settings → About phone → Software information → Build number** seven times (menu labels can vary).
3. Open **Settings → System management → Developer options** (location may vary), enable **USB debugging**, and connect the phone to this PC.
4. Unlock the phone and review the RSA fingerprint prompt. Authorize this computer only if you recognize and trust it.
5. In PowerShell, verify the connection:

   ```powershell
   adb devices -l
   ```

   The phone must show state `device`, not `unauthorized` or `offline`.

6. From the repository root, run:

   ```powershell
   python .\tools\device-bridge\vvf_device_bridge.py
   ```

   If more than one ADB device is connected, specify the exact serial shown by `adb devices -l`:

   ```powershell
   python .\tools\device-bridge\vvf_device_bridge.py --serial YOUR_DEVICE_SERIAL
   ```

The report is written to `vvf-device-report.json` in the current directory by default. Use `--output .\reports\vivo-y200e.json` to choose another PC path.

## Read-only command allowlist

After selecting a device in state `device`, the bridge invokes only:

- `adb -s SERIAL shell getprop PROPERTY` for a fixed list of non-secret build/device properties
- `adb -s SERIAL shell wm size`
- `adb -s SERIAL shell wm density`
- `adb -s SERIAL shell pm list features`

It also runs `adb version` and `adb devices -l` on the PC to validate the tool and enumerate connected ADB transports.

The script never accepts an arbitrary shell command. It does not call `adb install`, `push`, `pull`, `root`, `remount`, `reboot`, `sideload`, `shell settings`, or any write-capable device operation.

## Privacy

The report includes selected build identifiers, Android release/API level, display size/density, and declared package-manager hardware features. It intentionally excludes installed package lists, contacts, messages, media, accounts, Wi-Fi credentials, Bluetooth identifiers, and device serial properties.

Review the JSON report before sharing it. Build fingerprints and model identifiers can still help identify a device configuration.

## Disconnect / revoke authorization

When finished, unplug the cable. You can turn USB debugging off in Developer options. To revoke this PC's prior authorization, use **Revoke USB debugging authorizations** on the phone. These are manual phone-side actions; the bridge does not change them.

## Tests

From the repository root:

```powershell
python -m unittest discover -s tools\device-bridge\tests -v
```
