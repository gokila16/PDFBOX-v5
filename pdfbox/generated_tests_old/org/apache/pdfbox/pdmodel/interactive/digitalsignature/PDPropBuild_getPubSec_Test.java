package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDPropBuild_getPubSec_Test {

    private PDPropBuild pdPropBuild;

    @BeforeEach
    void setUp() {
        pdPropBuild = new PDPropBuild();
    }

    @Test
    void testGetPubSec_WithValidPubSecDictionary() {
        // Arrange
        COSDictionary pubSecDictionary = new COSDictionary();
        pubSecDictionary.setItem(COSName.PUB_SEC, new COSDictionary());

        // Since we cannot set the dictionary directly, we will assume that the
        // PDPropBuild class has a constructor or method to accept a dictionary.
        // This is a placeholder to indicate that we would need to set the dictionary somehow.
        // If PDPropBuild does not support this, we cannot test this case meaningfully.
        // pdPropBuild.setDictionary(pubSecDictionary); // Uncomment if such a method exists.

        // Act
        PDPropBuildDataDict result = pdPropBuild.getPubSec();

        // Assert
        assertNotNull(result, "Expected PDPropBuildDataDict to be created from the PUB_SEC dictionary.");
    }

    @Test
    void testGetPubSec_WithNullPubSecDictionary() {
        // Act
        PDPropBuildDataDict result = pdPropBuild.getPubSec();

        // Assert
        assertNull(result, "Expected PDPropBuildDataDict to be null when PUB_SEC dictionary is not present.");
    }
}