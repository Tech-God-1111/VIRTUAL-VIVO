# Virtual Vivo

**Virtual Vivo** is an independent Android-based environment that recreates selected Vivo/Funtouch-inspired experiences on top of a standard Android platform.

The project focuses on three things:
1. Recreating the visual experience: launcher, themes, icons, widgets, animations and system interface.
2. Building the **Virtual Vivo Framework (VVF)**: app-facing compatibility APIs and services that replace selected manufacturer-specific dependencies.
3. Integrating the experience with an Android 16 base while using the platform's supported hardware and system capabilities.

Virtual Vivo is **not** an attempt to extract or redistribute a complete Vivo firmware image. Manufacturer-specific behavior will be studied and reimplemented where practical. Proprietary Vivo assets, applications and code must only be used where the project has the necessary rights.

## Architecture
| Layer | Responsibility |
|---|---|
| Vivo Interface | Launcher experience, visual components, themes and widgets |
| Vivo Apps | Compatible apps and integrations |
| VVF Compatibility | Adapters for applications expecting selected Vivo APIs |
| VVF Services | Virtual device, theme, window and other framework services |
| VVF Core | Shared APIs, configuration, feature flags and device profile |
| Android 16 Base | Android runtime, platform services and hardware abstraction |

See [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) for architecture and module boundaries.

## Repository layout
- `vvf-core/` — core framework APIs and device profile
- `vvf-services/` — framework service implementations
- `vvf-compatibility/` — compatibility adapters
- `vivo-interface/` — launcher and visual experience
- `vivo-apps/` — compatible application integrations
- `android16-base/` — Android base integration and configuration
- `tools/` — development tools, including the USB ADB Device Bridge
- `tests/` — automated tests and compatibility checks
- `assets/` — project-owned or appropriately licensed visual assets

## Development status
**VVF Core 0.1.0** provides the first executable framework API surface.

**VVF Device Bridge 0.1.0** adds a PC-side, read-only USB ADB collector for an explicitly authorized Android reference device. It does not install software or modify the phone. See [docs/DEVICE_BRIDGE.md](docs/DEVICE_BRIDGE.md).

## Principles
- Build on standard Android APIs wherever possible.
- Reimplement behavior instead of depending on unavailable Vivo system classes.
- Keep compatibility adapters isolated from the core framework.
- Make hardware-dependent features degrade gracefully.
- Document API behavior and test it.
- Keep proprietary firmware, extracted APKs, private keys and device dumps out of Git.

## Documentation
- [Architecture](docs/ARCHITECTURE.md)
- [Roadmap](docs/ROADMAP.md)
- [Building and development](docs/BUILDING.md)
- [Compatibility strategy](docs/COMPATIBILITY.md)
- [USB ADB Device Bridge](docs/DEVICE_BRIDGE.md)
- [Contributing](CONTRIBUTING.md)

## Disclaimer
Virtual Vivo is an independent community development project and is not an official Vivo or Android product. Vivo and Funtouch OS are trademarks of their respective owner. Android is a trademark of Google LLC.
