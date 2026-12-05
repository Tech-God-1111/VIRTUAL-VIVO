# Roadmap

This roadmap is milestone-based. Items are not considered complete until implementation and verification exist.

## Phase 0 — Repository foundation

- [x] Establish repository structure
- [x] Document architecture and module boundaries
- [x] Define compatibility and asset-handling principles
- [ ] Select build system and language conventions
- [ ] Add continuous integration

## Phase 1 — VVF Core

- [ ] Define package naming and API versioning
- [ ] Implement OS identity and version model
- [ ] Implement virtual device profile
- [ ] Implement feature registry and capability queries
- [ ] Add unit tests and API documentation

## Phase 2 — Compatibility proof of concept

- [ ] Inventory required BBKLauncher2 Vivo API references
- [ ] Map required behavior to VVF APIs
- [ ] Implement an isolated compatibility adapter
- [ ] Validate installation and startup on Android 16 emulator
- [ ] Record unsupported functionality and remaining dependencies

## Phase 3 — Vivo Interface

- [ ] Establish visual design system
- [ ] Build initial launcher shell
- [ ] Add icon, wallpaper and theme support
- [ ] Add widget integration
- [ ] Add interface tests

## Phase 4 — VVF Services

- [ ] Theme service
- [ ] Device information service
- [ ] Window and multi-window capability abstraction
- [ ] Settings and configuration service
- [ ] Service lifecycle and permission model

## Phase 5 — Applications

- [ ] Evaluate Vivo Browser compatibility
- [ ] Evaluate Gallery compatibility
- [ ] Evaluate Weather and widget integrations
- [ ] Document app-specific dependencies

## Phase 6 — Android integration

- [ ] Define reproducible Android 16 emulator setup
- [ ] Integrate interface and services
- [ ] Add automated smoke tests
- [ ] Produce a documented development image or installable package

## Long-term direction

Explore deeper Android platform integration only after the app-level framework and interface are stable.
