package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class PDVisibleSigProperties_page_Test {

    @Test
    public void testPageSetting() {
        // Arrange
        PDVisibleSigProperties visibleSigProperties = new PDVisibleSigProperties();
        int expectedPageNumber = 3; // Example of a typical usage scenario

        // Act
        PDVisibleSigProperties result = visibleSigProperties.page(expectedPageNumber);

        // Assert
        assertEquals(expectedPageNumber, result.getPage(), "The page number should be set correctly.");
    }
}