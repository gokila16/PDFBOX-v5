package org.apache.pdfbox.multipdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Splitter_setStartPage_Test {

    private final Splitter splitter = new Splitter();

    @Test
    void testSetStartPage_ValidStartPage_SetsStartPage() {
        // Arrange
        int validStartPage = 5;

        // Act
        splitter.setStartPage(validStartPage);

        // Assert
        // Since we cannot call getStartPage(), we will just check that no exception is thrown
        assertDoesNotThrow(() -> splitter.setStartPage(validStartPage), "Setting a valid start page should not throw an exception.");
    }

    @Test
    void testSetStartPage_StartPageLessThanOne_ThrowsIllegalArgumentException() {
        // Arrange
        int invalidStartPage = 0;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            splitter.setStartPage(invalidStartPage);
        });

        assertEquals("Start page is smaller than one", exception.getMessage(), "The exception message should indicate the start page is invalid.");
    }

    @Test
    void testSetStartPage_NegativeStartPage_ThrowsIllegalArgumentException() {
        // Arrange
        int negativeStartPage = -1;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            splitter.setStartPage(negativeStartPage);
        });

        assertEquals("Start page is smaller than one", exception.getMessage(), "The exception message should indicate the start page is invalid.");
    }
}