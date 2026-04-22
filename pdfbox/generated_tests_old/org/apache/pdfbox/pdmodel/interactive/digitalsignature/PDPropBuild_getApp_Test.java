package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDPropBuild_getApp_Test {

    private PDPropBuild pdPropBuild;

    @BeforeEach
    void setUp() {
        // Initialize the PDPropBuild object before each test
        pdPropBuild = new PDPropBuild();
    }

    @Test
    void testGetAppReturnsNullWhenAppDictionaryIsNotPresent() {
        // Act: Call the getApp method without setting any dictionary
        PDPropBuildDataDict result = pdPropBuild.getApp();

        // Assert: Verify that the result is null
        assertNull(result, "Expected result to be null when APP dictionary is not present");
    }
}