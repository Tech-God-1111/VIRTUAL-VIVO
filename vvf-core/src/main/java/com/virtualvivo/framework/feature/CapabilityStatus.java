package com.virtualvivo.framework.feature;

/**
 * Describes how a capability is provided by the current Virtual Vivo runtime.
 */
public enum CapabilityStatus {
    /** The capability is provided directly by the Android platform. */
    NATIVE,

    /** The capability is implemented by Virtual Vivo. */
    VVF_IMPLEMENTED,

    /** The capability is approximated without the original implementation or hardware. */
    SIMULATED,

    /** The capability is not available in the current runtime. */
    UNAVAILABLE;

    /** Returns whether callers may attempt to use this capability. */
    public boolean isAvailable() {
        return this != UNAVAILABLE;
    }
}
