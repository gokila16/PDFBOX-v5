package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PageMode_fromString_Test {

    @Test
    void testFromString_ValidValue_ReturnsNonNullPageMode() {
        // Arrange
        String validPageModeValue = "UseNone"; // Placeholder for a valid PageMode value

        // Act
        PageMode result = PageMode.fromString(validPageModeValue);

        // Assert
        assertNotNull(result, "Expected a non-null PageMode for input 'UseNone'");
    }

    @Test
    void testFromString_InvalidValue_ThrowsIllegalArgumentException() {
        // Arrange
        String invalidPageModeValue = "InvalidMode";

        // Act & Assert
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> {
            PageMode.fromString(invalidPageModeValue);
        });

        assertEquals("InvalidMode", thrown.getMessage(), "Expected exception message to match the invalid input");
    }
}