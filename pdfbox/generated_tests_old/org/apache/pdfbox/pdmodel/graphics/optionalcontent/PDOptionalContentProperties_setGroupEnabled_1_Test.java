package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDOptionalContentProperties_setGroupEnabled_1_Test {

    private PDOptionalContentProperties optionalContentProperties;
    private PDOptionalContentGroup testGroup;

    @BeforeEach
    void setUp() {
        optionalContentProperties = new PDOptionalContentProperties();
        
        // Initialize the COSDictionary with a valid entry
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.NAME, COSName.getPDFName("TestGroup"));
        
        testGroup = new PDOptionalContentGroup(cosDictionary);
    }

    @Test
    void testEnableGroup() {
        // Act
        boolean wasPreviouslyEnabled = optionalContentProperties.setGroupEnabled(testGroup, true);

        // Assert
        assertFalse(wasPreviouslyEnabled, "The group should not have been previously enabled.");
    }

    @Test
    void testDisableGroup() {
        // First, enable the group
        optionalContentProperties.setGroupEnabled(testGroup, true);

        // Act
        boolean wasPreviouslyEnabled = optionalContentProperties.setGroupEnabled(testGroup, false);

        // Assert
        assertTrue(wasPreviouslyEnabled, "The group should have been previously enabled.");
    }

    @Test
    void testEnableGroupWhenPreviouslyDisabled() {
        // First, disable the group
        optionalContentProperties.setGroupEnabled(testGroup, false);

        // Act
        boolean wasPreviouslyEnabled = optionalContentProperties.setGroupEnabled(testGroup, true);

        // Assert
        assertFalse(wasPreviouslyEnabled, "The group should not have been previously enabled.");
    }
}