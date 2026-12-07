# Vivo Y200e 5G device target (research stage)

Target reported by the reference device: model V2336, platform Qualcomm SM4450, build codename V2327, Android 16 / SDK 36.

This directory is intentionally documentation-only until the board-specific implementation is verified.

Planned files (create only when evidence supports their contents):
- `AndroidProducts.mk` — product registration.
- `BoardConfig.mk` — verified architecture, boot header, partition and AVB build settings.
- `device.mk` — packages, overlays and device configuration.
- product makefile — product name and inheritance.
- `fstab.*` — verified mount and logical-partition definitions.
- `init/` — device init configuration based on verified source.
- `sepolicy/` — narrowly scoped device policy.
- `overlay/` — resource overlays.
- `proprietary-files.txt` — audited, licensed vendor file inventory.

Do not add guessed values. The Android 14 QPST package is not an Android 16 image set, and the currently inspected SM4450 6.6.127 QRD source is not yet proven to match this Vivo board.
