package com.virtualvivo.framework.device;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeviceProfileTest {
    @Test
    void storesLogicalDeviceIdentity() {
        DeviceProfile profile = new DeviceProfile(
                "android16-emulator", "Virtual Vivo", "VVF Emulator", 36);

        assertEquals("android16-emulator", profile.getProfileName());
        assertEquals("Virtual Vivo", profile.getManufacturer());
        assertEquals("VVF Emulator", profile.getModel());
        assertEquals(36, profile.getAndroidApiLevel());
    }

    @Test
    void rejectsInvalidApiLevel() {
        assertThrows(IllegalArgumentException.class,
                () -> new DeviceProfile("test", "Virtual Vivo", "Test", 0));
    }
}
