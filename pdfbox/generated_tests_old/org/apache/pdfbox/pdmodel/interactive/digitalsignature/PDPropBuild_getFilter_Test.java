package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDPropBuild_getFilter_Test {

    private PDPropBuild pdPropBuild;

    @BeforeEach
    void setUp() {
        pdPropBuild = new PDPropBuild();
    }

    @Test
    void testGetFilter_WithValidFilterDictionary_ReturnsPDPropBuildDataDict() {
        // Arrange
        COSDictionary filterDictionary = new COSDictionary();
        filterDictionary.setItem(COSName.FILTER, new COSDictionary()); // Simulating a valid filter
        pdPropBuild.setFilterDictionary(filterDictionary); // Assuming there's a method to set the filter dictionary

        // Act
        PDPropBuildDataDict result = pdPropBuild.getFilter(); // Call getFilter directly

        // Assert
        assertNotNull(result, "Expected PDPropBuildDataDict to be returned when a valid filter dictionary is provided.");
    }

    @Test
    void testGetFilter_WithNullFilterDictionary_ReturnsNull() {
        // Arrange
        // No need to set a dictionary, just call getFilter directly

        // Act
        PDPropBuildDataDict result = pdPropBuild.getFilter(); // Call getFilter directly

        // Assert
        assertNull(result, "Expected null to be returned when the filter dictionary is null.");
    }
}