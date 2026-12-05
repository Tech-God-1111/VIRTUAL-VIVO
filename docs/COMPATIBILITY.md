# Compatibility strategy

## Why a compatibility layer is needed

Vivo applications may call manufacturer-specific APIs and services that are absent from a standard Android build. Examples discovered during launcher analysis include:

- `android.os.FtBuild`
- `android.util.FtFeature`
- `android.util.FtDeviceInfo`

These references may be backed by framework classes, system services, resources, permissions and hardware integrations. Extracting an application package alone does not provide those dependencies.

## VVF approach

Virtual Vivo will expose its own APIs under a project-owned namespace, for example:

- `com.virtualvivo.framework.build.FtBuild`
- `com.virtualvivo.framework.feature.FtFeature`
- `com.virtualvivo.framework.device.FtDeviceInfo`

The final package names and method signatures will be defined in the API design phase.

For each target application:

1. Inventory referenced Vivo classes, methods, fields, resources and permissions.
2. Determine which behaviors are actually required.
3. Implement the required behavior in VVF where practical.
4. Use an isolated app adapter or controlled bytecode/resource transformation when needed.
5. Test on the target Android version.
6. Document unsupported behavior.

## Important Android constraint

Ordinary applications cannot freely replace framework classes in reserved namespaces such as `android.os`. VVF will not assume that defining a class with the same name inside an APK makes it a platform framework class.

A system-level implementation would require deliberate Android platform integration and is a later project phase.

## Capability levels

Compatibility should report one of:

- **Native** — provided by the Android platform.
- **VVF implemented** — implemented by Virtual Vivo.
- **Simulated** — behavior is approximated without the original hardware or service.
- **Unavailable** — cannot be provided in the current environment.

## Legal and security boundaries

Do not bypass device security, extract protected partitions, or redistribute proprietary firmware. Use only files and assets that the project is authorized to use.
