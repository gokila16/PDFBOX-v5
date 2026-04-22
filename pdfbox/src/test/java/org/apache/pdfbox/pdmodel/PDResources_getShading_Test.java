package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDResourcesTest {

    @Test
    void testPDResourcesInstantiation() throws Exception {
        // Reference PDResources as a type and constructor call
        PDResources resources = new PDResources();
        assertNotNull(resources, "PDResources object should not be null after instantiation.");
        assertTrue(resources.getFontNames().isEmpty(), "Newly created PDResources should have no fonts initially.");
        assertTrue(resources.getXObjectNames().isEmpty(), "Newly created PDResources should have no XObjects initially.");
    }

    @Test
    void testPDResourcesTypeReference() throws Exception {
        // Reference PDResources as a type
        PDResources resources;
        resources = new PDResources(); // Reference as a constructor call
        assertNotNull(resources);
    }
}