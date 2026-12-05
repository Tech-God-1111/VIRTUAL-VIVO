# Contributing

Thanks for your interest in Virtual Vivo.

## Project direction

Virtual Vivo is an independent Android-based environment. Contributions should favor standard Android APIs and isolated compatibility adapters over invasive changes to the Android platform.

## Guidelines

- Keep modules focused and avoid cross-module implementation leakage.
- Document public APIs and compatibility behavior.
- Add tests for new framework behavior.
- Do not commit device dumps, private keys, proprietary firmware, extracted APKs or assets without redistribution rights.
- Do not claim that an API is implemented until its behavior has been verified.
- Keep emulator-only assumptions explicit.

## Changes

1. Describe the problem and intended behavior.
2. Identify the module responsible for the change.
3. Include tests or reproducible verification steps.
4. Update the relevant documentation.

## Current status

The repository is in its foundation phase. Build conventions and module APIs will be established before implementation modules are expanded.
