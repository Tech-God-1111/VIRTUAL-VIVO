# Tools

Development and analysis utilities for Virtual Vivo.

## VVF Device Bridge

[`device-bridge/`](device-bridge/README.md) contains a PC-side Python tool that collects a minimal device profile from an explicitly authorized Android phone over USB ADB. It is deliberately read-only and does not install software or modify the connected phone.

Run its tests from the repository root:

```powershell
python -m unittest discover -s tools\device-bridge\tests -v
```
