# VVF Device Bridge — USB ADB safety design

## Purpose
The Device Bridge connects the development PC to a physical Android reference device so Virtual Vivo can build a verified device profile. The first target is the Vivo Y200e. It is a host-side diagnostic utility, not a system service, and does not need to be installed on the phone.

## Trust boundary
- USB debugging is enabled manually by the device owner.
- The phone's Android RSA authorization prompt is accepted manually.
- The tool refuses unauthorized, offline, missing, or ambiguous ADB targets.
- ADB commands are passed as argument arrays; no host shell is invoked.
- Device shell commands are hard-coded, read-only queries.
- The JSON report is written only to the development PC.

## Initial data contract
The first report captures selected product/build properties, Android release/API/security patch, display size/density, and package-manager declared hardware features. It does not collect installed packages, app data, accounts, contacts, messages, media, location, Wi-Fi credentials, Bluetooth addresses, or arbitrary system properties.

## Allowed ADB device operations
- `shell getprop PROPERTY` for keys listed in `PROPERTY_ALLOWLIST`
- `shell wm size`
- `shell wm density`
- `shell pm list features`

The host-side `adb version` and `adb devices -l` commands validate ADB and identify connected transports. No user-provided command is forwarded to an ADB shell. No install, push, pull, root, remount, reboot, settings mutation, package enumeration, or filesystem access is implemented.

See [tools/device-bridge/README.md](../tools/device-bridge/README.md) for setup, authorization, execution, report location, and revocation steps.

## Future direction
A later VVF integration can import the JSON report into a versioned device-profile model. Any broader collection must be separately documented, narrowly scoped, and explicitly approved. The original Funtouch OS remains the phone's active operating system throughout this workflow.
