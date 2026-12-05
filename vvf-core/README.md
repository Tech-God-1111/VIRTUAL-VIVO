# VVF Core

The foundational API and data-model module for the Virtual Vivo Framework.

## Responsibilities

- Public VVF API contracts
- OS identity and version model
- Virtual device profile
- Feature registry and capability states
- Shared configuration and API versioning

## Initial API candidates

- `VirtualVivoBuild` — Virtual Vivo identity and version information
- `DeviceProfile` — logical device model and capability profile
- `FeatureRegistry` — feature availability queries
- `CapabilityStatus` — native, VVF implemented, simulated or unavailable

Names and signatures are provisional until the API design milestone.

## Rules

- Do not define replacements inside reserved `android.*` namespaces.
- Keep this module free of UI and application-specific dependencies.
- Prefer deterministic, testable behavior.
