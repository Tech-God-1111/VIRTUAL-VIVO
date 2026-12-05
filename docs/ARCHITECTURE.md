# Architecture

## Goal

Virtual Vivo recreates selected Vivo/Funtouch-inspired user experiences on a standard Android base. It does not attempt to reproduce the complete proprietary Vivo firmware.

## Layer model

```text
+------------------------------------------------------+
|                 Vivo Interface                       |
| Launcher | Widgets | Themes | System UI experiences  |
+------------------------------------------------------+
|                    Vivo Apps                         |
| Compatible apps and application integrations         |
+------------------------------------------------------+
|                VVF Compatibility                      |
| App adapters | API redirects | Compatibility checks  |
+------------------------------------------------------+
|                   VVF Services                        |
| Theme | Device profile | Window | Settings services  |
+------------------------------------------------------+
|                     VVF Core                          |
| Public APIs | Feature flags | Configuration | Models |
+------------------------------------------------------+
|                  Android 16 Base                      |
| Android runtime | Platform APIs | HALs | Drivers       |
+------------------------------------------------------+
```

## Module responsibilities

### VVF Core (`vvf-core`)

Defines stable, app-facing Virtual Vivo APIs and shared models. Initial API candidates include:

- OS identity and version information
- Device profile and capability information
- Feature availability and feature flags
- Search and device-tier profile values
- Configuration access

These APIs belong to Virtual Vivo packages, not reserved Android namespaces such as `android.os` or `android.util`.

### VVF Services (`vvf-services`)

Implements service-level behavior behind VVF APIs. Services should use Android platform APIs when available and expose explicit unsupported/degraded states when a capability cannot be provided.

### VVF Compatibility (`vvf-compatibility`)

Contains adapters for applications that expect manufacturer-specific classes or behavior. Compatibility work should be isolated per application and should not contaminate VVF Core with app-specific workarounds.

### Vivo Interface (`vivo-interface`)

Contains the user-facing experience: launcher, home screen, app drawer, widgets, themes, icons, wallpapers, animations and system-interface components.

### Vivo Apps (`vivo-apps`)

Contains integrations and compatibility work for selected applications. Each application must be evaluated independently; copying an APK does not guarantee compatibility with standard Android.

### Android 16 Base (`android16-base`)

Documents and manages the Android base integration. The initial target is an Android 16 emulator environment. This repository does not currently contain a complete AOSP source tree or a custom system image.

## Dependency direction

- Interface and compatible apps may consume VVF public APIs.
- Compatibility adapters may consume VVF Core and VVF Services.
- VVF Services may consume VVF Core and Android platform APIs.
- VVF Core should remain independent of UI and app-specific code.
- The Android base must not depend on Vivo application implementation details.

## Compatibility principles

1. Prefer native Android functionality.
2. Reimplement only the Vivo behavior that is needed.
3. Keep API signatures and behavior documented.
4. Make unavailable hardware capabilities explicit.
5. Test compatibility at the smallest practical scope.
