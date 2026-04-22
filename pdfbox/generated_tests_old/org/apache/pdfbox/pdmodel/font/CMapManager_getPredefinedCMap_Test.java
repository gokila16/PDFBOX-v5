package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CMapManager_getPredefinedCMap_Test {

    @Test
    public void testGetPredefinedCMap_WithInvalidCMapName_ThrowsIOException() {
        // Arrange
        String invalidCMapName = "Invalid-CMap-Name"; // Example of an invalid CMap name
        
        // Act & Assert
        assertThrows(IOException.class, () -> {
            CMapManager.getPredefinedCMap(invalidCMapName);
        }, "An IOException should be thrown for an invalid CMap name.");
    }

    @Test
    public void testGetPredefinedCMap_WithValidCMapName_ReturnsNonNull() throws IOException {
        // Arrange
        String validCMapName = "Adobe-GB1-UCS2"; // Example of a valid CMap name
        
        // Act
        CMap actualCMap = CMapManager.getPredefinedCMap(validCMapName);
        
        // Assert
        // Check that the returned CMap is not null
        assertNotNull(actualCMap, "CMap should not be null for a valid name.");
    }
}