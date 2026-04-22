package org.apache.pdfbox.filter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import javax.imageio.ImageReader;

class Filter_findImageReader_Test {

    @Test
    void testFindImageReader_WithValidFormatName_ShouldReturnImageReader() {
        // Arrange
        String validFormatName = "png"; // Assuming "png" is a valid format
        String errorCause = "Test case for valid format";

        // Act
        try {
            ImageReader imageReader = Filter.findImageReader(validFormatName, errorCause);

            // Assert
            assertNotNull(imageReader, "Expected a non-null ImageReader for format: " + validFormatName);
            assertEquals("png", imageReader.getFormatName(), "Expected ImageReader to match the requested format.");
        } catch (MissingImageReaderException e) {
            fail("Expected no exception, but got: " + e.getMessage());
        }
    }

    @Test
    void testFindImageReader_WithInvalidFormatName_ShouldThrowMissingImageReaderException() {
        // Arrange
        String invalidFormatName = "invalidFormat"; // An invalid format
        String errorCause = "Test case for invalid format";

        // Act & Assert
        MissingImageReaderException exception = assertThrows(MissingImageReaderException.class, () -> {
            Filter.findImageReader(invalidFormatName, errorCause);
        });

        // Verify the exception message
        assertEquals("Cannot read invalidFormat image: Test case for invalid format", exception.getMessage());
    }

    @Test
    void testFindImageReader_WithNullFormatName_ShouldThrowMissingImageReaderException() {
        // Arrange
        String nullFormatName = null; // Null format
        String errorCause = "Test case for null format";

        // Act & Assert
        MissingImageReaderException exception = assertThrows(MissingImageReaderException.class, () -> {
            Filter.findImageReader(nullFormatName, errorCause);
        });

        // Verify the exception message
        assertEquals("Cannot read null image: Test case for null format", exception.getMessage());
    }
}