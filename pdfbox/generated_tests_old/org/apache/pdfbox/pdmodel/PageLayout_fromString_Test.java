package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PageLayout_fromString_Test {

    @Test
    void testFromString_ValidValue_ReturnsNonNull() {
        // Arrange
        String validValue = "SinglePage"; // Using a placeholder value

        // Act
        PageLayout result = PageLayout.fromString(validValue);

        // Assert
        assertNotNull(result, "Expected a non-null PageLayout for input 'SinglePage'");
    }

    @Test
    void testFromString_InvalidValue_ThrowsIllegalArgumentException() {
        // Arrange
        String invalidValue = "InvalidLayout"; // This value is not part of the PageLayout enum

        // Act & Assert
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> {
            PageLayout.fromString(invalidValue);
        });

        // Adjust the expected message to match the actual message
        assertEquals(invalidValue, thrown.getMessage(), "Expected exception message to match the invalid input");
    }
}