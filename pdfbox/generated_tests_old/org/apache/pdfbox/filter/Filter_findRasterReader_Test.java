package org.apache.pdfbox.filter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import java.io.IOException;
import java.util.Iterator;

class Filter_findRasterReader_Test {

    @Test
    void testFindRasterReader_ValidFormat_ReturnsReader() throws MissingImageReaderException {
        // Arrange
        String validFormatName = "png"; // Assuming PNG is a valid format
        String errorCause = "Test case for valid format";

        // Act
        ImageReader imageReader = Filter.findRasterReader(validFormatName, errorCause);

        // Assert
        assertNotNull(imageReader, "Expected a non-null ImageReader for valid format");
        assertTrue(imageReader.canReadRaster(), "Expected the ImageReader to be able to read raster");
    }

    @Test
    void testFindRasterReader_InvalidFormat_ThrowsException() {
        // Arrange
        String invalidFormatName = "invalidFormat"; // An invalid format
        String errorCause = "Test case for invalid format";

        // Act & Assert
        MissingImageReaderException exception = assertThrows(MissingImageReaderException.class, () -> {
            Filter.findRasterReader(invalidFormatName, errorCause);
        });

        // Verify the exception message
        assertEquals("Cannot read invalidFormat image: Test case for invalid format", exception.getMessage());
    }

    @Test
    void testFindRasterReader_EmptyFormat_ThrowsException() {
        // Arrange
        String emptyFormatName = ""; // An empty format
        String errorCause = "Test case for empty format";

        // Act & Assert
        MissingImageReaderException exception = assertThrows(MissingImageReaderException.class, () -> {
            Filter.findRasterReader(emptyFormatName, errorCause);
        });

        // Verify the exception message
        assertEquals("Cannot read  image: Test case for empty format", exception.getMessage());
    }
}