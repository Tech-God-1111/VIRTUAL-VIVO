package com.virtualvivo.framework.feature;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class FeatureRegistryTest {
    @Test
    void registersAndFindsAvailableFeature() {
        FeatureRegistry registry = new FeatureRegistry();
        registry.register(new FeatureDescriptor(
                "system.theme", CapabilityStatus.VVF_IMPLEMENTED, "Theme support"));

        assertTrue(registry.isAvailable("system.theme"));
        assertEquals(
                CapabilityStatus.VVF_IMPLEMENTED,
                registry.find("system.theme").orElseThrow().getStatus());
    }

    @Test
    void unknownAndUnavailableFeaturesAreNotAvailable() {
        FeatureRegistry registry = new FeatureRegistry();
        registry.register(new FeatureDescriptor(
                "device.fingerprint", CapabilityStatus.UNAVAILABLE, "No emulator sensor"));

        assertFalse(registry.isAvailable("device.fingerprint"));
        assertFalse(registry.isAvailable("unknown.feature"));
    }

    @Test
    void snapshotIsImmutableAndSorted() {
        FeatureRegistry registry = new FeatureRegistry();
        registry.register(new FeatureDescriptor("z.last", CapabilityStatus.SIMULATED, ""));
        registry.register(new FeatureDescriptor("a.first", CapabilityStatus.NATIVE, ""));

        Map<String, FeatureDescriptor> snapshot = registry.snapshot();

        assertEquals("a.first", snapshot.keySet().iterator().next());
        assertThrows(UnsupportedOperationException.class, snapshot::clear);
    }

    @Test
    void rejectsBlankFeatureIdentifiers() {
        FeatureRegistry registry = new FeatureRegistry();
        assertThrows(IllegalArgumentException.class,
                () -> registry.find("  "));
    }
}
