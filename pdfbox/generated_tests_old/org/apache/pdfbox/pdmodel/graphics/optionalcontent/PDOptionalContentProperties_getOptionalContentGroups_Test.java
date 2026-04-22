package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.Collections;

class PDOptionalContentProperties_getOptionalContentGroups_Test {

    private PDOptionalContentProperties optionalContentProperties;

    @BeforeEach
    void setUp() {
        optionalContentProperties = new PDOptionalContentProperties();
    }

    @Test
    void testGetOptionalContentGroups_ReturnsEmptyCollection() {
        // Act
        Collection<PDOptionalContentGroup> optionalContentGroups = optionalContentProperties.getOptionalContentGroups();

        // Assert
        assertNotNull(optionalContentGroups, "The collection of optional content groups should not be null.");
        assertEquals(0, optionalContentGroups.size(), "The size of the optional content groups should be 0.");
    }

    // Additional tests can be added here as needed
}