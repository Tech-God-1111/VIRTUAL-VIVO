# Vivo Y200e 5G device-porting workspace

Target reference device: Vivo Y200e 5G (reported model V2336 / platform SM4450, device build codename V2327). This document tracks research and porting readiness; it is not a flash guide.

## Safety
- Keep the daily-use reference phone unchanged. Use read-only ADB collection only.
- Do not unlock, root, flash, boot test images, write partitions, or run EDL operations as part of this research.
- Never use firmware from another model or region as a device image.
- Do not commit proprietary APKs, firmware images, partition dumps, private data, signing keys, or credentials.

## Current evidence
- Reference phone reports Android 16 / SDK 36 and SM4450.
- Bootloader is locked and AVB is enforcing.
- Phone reports kernel 5.10.246.
- Available SM4450 source archive reports kernel 6.6.127 and currently exposes only Qualcomm SM4450 QRD DTS files. Exact Vivo board match is unverified.
- Android 14 QPST archive references boot, dtbo, vendor_boot, vm-bootsys and recovery images in XML, but the checked ZIP contains only vendor_boot.img among those five image names. It is a reference archive, not a complete boot-image set.

## Porting workstreams
1. Establish a reproducible AOSP 16 build environment on a supported Linux host.
2. Build and boot a generic emulator target before device work.
3. Document the exact device hardware, partition map, VINTF, properties, init services, SELinux policy and kernel interface using read-only evidence.
4. Identify a kernel source that matches the actual device kernel branch and board; do not infer a match from SoC name alone.
5. Audit required proprietary vendor components and licensing before any integration.
6. Create device makefiles and product configuration only after values are verified.

## Readiness rule
`BoardConfig.mk`, `device.mk`, product makefiles, fstab, init rc, sepolicy and proprietary blob lists must not contain guessed partition sizes, paths, interfaces or firmware. Until verified, keep them as documented TODOs rather than buildable-looking placeholders.

## Next milestone
Complete host build-environment setup and a generic AOSP build. Then prepare a device evidence matrix before generating device-specific build files.
