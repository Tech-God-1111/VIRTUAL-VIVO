package com.virtualvivo.framework.build;

/**
 * Identifies the Virtual Vivo environment.
 *
 * <p>This is a Virtual Vivo API. It deliberately does not attempt to define or
 * replace classes in Android's reserved {@code android.*} namespaces.</p>
 */
public final class VirtualVivoBuild {
    public static final String BRAND = "Virtual Vivo";
    public static final String OS_NAME = "Virtual Vivo OS";
    public static final String VERSION_NAME = "0.1.0";
    public static final int VERSION_MAJOR = 0;
    public static final int VERSION_MINOR = 1;
    public static final int VERSION_PATCH = 0;

    private VirtualVivoBuild() {
        // Utility class.
    }

    /** Returns the human-readable Virtual Vivo OS name. */
    public static String getOsName() {
        return OS_NAME;
    }

    /** Returns the Virtual Vivo framework version. */
    public static String getVersionName() {
        return VERSION_NAME;
    }
}
