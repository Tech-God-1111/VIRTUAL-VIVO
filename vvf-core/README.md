# VVF Core

**VVF Core 0.1.0** is the first executable module of the Virtual Vivo Framework.

## Implemented API

- `VirtualVivoBuild` — Virtual Vivo identity and version constants.
- `DeviceProfile` — immutable logical device profile, including Android API level.
- `CapabilityStatus` — distinguishes native, VVF-implemented, simulated and unavailable capabilities.
- `FeatureDescriptor` — immutable description of one registered capability.
- `FeatureRegistry` — thread-safe registry with lookup, availability checks and immutable sorted snapshots.

## Build and test

Requires JDK 17 and Gradle 8.10.2 or newer.

From the repository root:

```powershell
gradle :vvf-core:test
```

The GitHub Actions workflow at `.github/workflows/vvf-core-ci.yml` runs this test task on pushes and pull requests affecting VVF Core or build configuration.

## API design rules

- Do not define replacements inside reserved `android.*` namespaces.
- Keep this module free of UI and application-specific dependencies.
- Prefer deterministic, testable behavior.
- Represent simulated and unavailable capabilities explicitly.
- Keep device profiles descriptive; do not claim physical hardware that the runtime does not possess.

## Next

The next API milestone is a versioned device-profile configuration and a feature mapping based on verified Vivo launcher dependencies.
