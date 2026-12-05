package com.virtualvivo.framework.feature;

import java.util.Objects;

/** Immutable description of a feature known to the VVF feature registry. */
public final class FeatureDescriptor {
    private final String id;
    private final CapabilityStatus status;
    private final String description;

    public FeatureDescriptor(String id, CapabilityStatus status, String description) {
        this.id = requireText(id, "id");
        this.status = Objects.requireNonNull(status, "status");
        this.description = description == null ? "" : description.trim();
    }

    public String getId() {
        return id;
    }

    public CapabilityStatus getStatus() {
        return status;
    }

    public String getDescription() {
        return description;
    }

    public boolean isAvailable() {
        return status.isAvailable();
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
