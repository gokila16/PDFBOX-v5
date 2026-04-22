package org.apache.pdfbox.filter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class FilterFactory_getFilter_Test {

    private FilterFactory filterFactory;

    @BeforeEach
    void setUp() {
        // Assuming FilterFactory has a static method to get an instance
        filterFactory = new FilterFactory(); // Direct instantiation if no static method is available
    }

    @Test
    void testGetFilter_ValidFilterName_ReturnsCorrectFilter() throws IOException {
        // Arrange
        COSName validFilterName = COSName.FLATE_DECODE; // Ensure COSName is imported correctly

        // Act
        Filter resultFilter = filterFactory.getFilter(validFilterName);

        // Assert
        assertEquals(FlateFilter.class, resultFilter.getClass(), "The returned filter should be an instance of FlateFilter.");
    }

    @Test
    void testGetFilter_InvalidFilterName_ThrowsIOException() {
        // Arrange
        COSName invalidFilterName = COSName.UNKNOWN_FILTER; // Ensure COSName is imported correctly

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            filterFactory.getFilter(invalidFilterName);
        });

        // Verify the exception message
        assertEquals("Invalid filter: " + invalidFilterName, exception.getMessage());
    }
}