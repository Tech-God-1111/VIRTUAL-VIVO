package com.virtualvivo.framework.feature;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * Thread-safe registry of capabilities exposed by the current VVF runtime.
 *
 * <p>Feature identifiers should be stable, lowercase, dot-separated names,
 * such as {@code system.theme} or {@code device.fingerprint}.</p>
 */
public final class FeatureRegistry {
    private final ConcurrentMap<String, FeatureDescriptor> features =
            new ConcurrentHashMap<>();

    /**
     * Adds or replaces a feature descriptor.
     *
     * @param descriptor descriptor to register
     */
    public void register(FeatureDescriptor descriptor) {
        Objects.requireNonNull(descriptor, "descriptor");
        features.put(descriptor.getId(), descriptor);
    }

    /**
     * Returns a descriptor when the identifier is registered.
     *
     * @param featureId stable feature identifier
     * @return matching descriptor, or empty when unknown
     */
    public Optional<FeatureDescriptor> find(String featureId) {
        String id = requireFeatureId(featureId);
        return Optional.ofNullable(features.get(id));
    }

    /**
     * Returns whether a registered feature is available.
     * Unknown features are treated as unavailable.
     */
    public boolean isAvailable(String featureId) {
        return find(featureId)
                .map(FeatureDescriptor::isAvailable)
                .orElse(false);
    }

    /**
     * Returns an immutable, identifier-sorted snapshot of registered features.
     */
    public Map<String, FeatureDescriptor> snapshot() {
        return Collections.unmodifiableMap(new TreeMap<>(features));
    }

    /** Removes all registered descriptors. Primarily useful for controlled reinitialization and tests. */
    public void clear() {
        features.clear();
    }

    private static String requireFeatureId(String value) {
        Objects.requireNonNull(value, "featureId");
        String id = value.trim();
        if (id.isEmpty()) {
            throw new IllegalArgumentException("featureId must not be blank");
        }
        return id;
    }
}
