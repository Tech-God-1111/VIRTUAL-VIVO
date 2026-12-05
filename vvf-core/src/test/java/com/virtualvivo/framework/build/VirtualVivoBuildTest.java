package com.virtualvivo.framework.build;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class VirtualVivoBuildTest {
    @Test
    void exposesInitialProjectIdentity() {
        assertEquals("Virtual Vivo", VirtualVivoBuild.BRAND);
        assertEquals("Virtual Vivo OS", VirtualVivoBuild.getOsName());
        assertEquals("0.1.0", VirtualVivoBuild.getVersionName());
        assertNotNull(VirtualVivoBuild.VERSION_MAJOR);
    }
}
