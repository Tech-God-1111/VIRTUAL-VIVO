# Building and development

## Current status

The repository currently contains architecture and project scaffolding only. No application or framework module has a build target yet.

## Development target

The initial development target is an Android 16 (API 36) emulator. A standard Android emulator is the baseline; physical-device support will be evaluated separately.

## Planned toolchain

The implementation toolchain will be selected in Phase 0. Candidate technologies:

- Android Studio and Android SDK
- Gradle for Android application and library modules
- Kotlin for new Android-facing code, with Java interoperability where useful
- JUnit for JVM tests and Android instrumentation tests where appropriate

These are proposed conventions, not yet enforced build requirements.

## Local environment

Keep SDK paths and machine-specific settings outside version control. Do not commit signing keys, local properties, emulator images or proprietary device dumps.

## First build milestone

The first executable build will be a minimal VVF Core library with unit tests. The repository should not claim to build an OS image until a reproducible image build actually exists.
