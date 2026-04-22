package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDSignature_getPropBuild_Test {

    private PDSignature pdSignature;

    @BeforeEach
    void setUp() {
        // Initialize PDSignature with an empty COSDictionary
        pdSignature = new PDSignature(new COSDictionary());
    }

    @Test
    void testGetPropBuild_WhenPropBuildExists_ShouldReturnPDPropBuild() {
        // Arrange
        COSDictionary propBuildDictionary = new COSDictionary();
        propBuildDictionary.setItem(COSName.PROP_BUILD, new COSDictionary());
        
        // Assuming there's a way to set the dictionary in the constructor or through another method
        pdSignature = new PDSignature(propBuildDictionary); // Use the constructor with the dictionary

        // Act
        PDPropBuild result = pdSignature.getPropBuild();

        // Assert
        assertNotNull(result, "Expected PDPropBuild to be returned when PROP_BUILD exists.");
    }

    @Test
    void testGetPropBuild_WhenPropBuildDoesNotExist_ShouldReturnNull() {
        // Act
        PDPropBuild result = pdSignature.getPropBuild();

        // Assert
        assertNull(result, "Expected null to be returned when PROP_BUILD does not exist.");
    }
}