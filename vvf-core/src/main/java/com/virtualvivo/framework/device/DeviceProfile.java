package com.virtualvivo.framework.device;

import java.util.Objects;

/**
 * Immutable logical device profile used by VVF feature and compatibility code.
 *
 * <p>This profile describes the runtime presented to applications. It does not
 * claim that the emulator has the physical hardware of a Vivo handset.</p>
 */
public final class DeviceProfile {
    private final String profileName;
    private final String manufacturer;
    private final String model;
    private final int androidApiLevel;

    public DeviceProfile(
            String profileName,
            String manufacturer,
            String model,
            int androidApiLevel) {
        this.profileName = requireText(profileName, "profileName");
        this.manufacturer = requireText(manufacturer, "manufacturer");
        this.model = requireText(model, "model");
        if (androidApiLevel < 1) {
            throw new IllegalArgumentException("androidApiLevel must be positive");
        }
        this.androidApiLevel = androidApiLevel;
    }

    public String getProfileName() {
        return profileName;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getModel() {
        return model;
    }

    public int getAndroidApiLevel() {
        return androidApiLevel;
    }

    private static String requireText(String value, String name) {
        Objects.requireNonNull(value, name);
        String trimmed = value.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(name + " must not be blank");
        }
        return trimmed;
    }
}
