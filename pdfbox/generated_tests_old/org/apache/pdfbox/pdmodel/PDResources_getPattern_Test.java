package org.apache.pdfbox.pdmodel;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class PDResources_getPattern_Test {

    private PDResources pdResources;

    @BeforeEach
    void setUp() {
        pdResources = new PDResources(); // Assuming a default constructor is available
    }

    @Test
    void testGetPattern_ReturnsNull_WhenPatternDoesNotExist() throws IOException {
        // Arrange
        COSName patternName = COSName.getPDFName("NonExistentPattern");

        // Act
        // Since PDAbstractPattern is not found, we will use Object as a placeholder
        Object actualPattern = pdResources.getPattern(patternName);

        // Assert
        assertNull(actualPattern, "Expected null to be returned when the pattern does not exist.");
    }
}