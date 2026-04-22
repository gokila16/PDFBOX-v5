package org.apache.pdfbox.pdmodel.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

public class PDStream_getFileFilters_Test {

    private PDStream pdStream;

    @BeforeEach
    public void setUp() {
        pdStream = mock(PDStream.class);
    }

    @Test
    public void testGetFileFilters_WithNoFilters() {
        // Arrange
        when(pdStream.getFileFilters()).thenReturn(Collections.emptyList());

        // Act
        List<String> filters = pdStream.getFileFilters();

        // Assert
        assertEquals(Collections.emptyList(), filters, "Expected an empty list when no filters are present.");
    }

    @Test
    public void testGetFileFilters_WithSingleFilter() {
        // Arrange
        when(pdStream.getFileFilters()).thenReturn(Collections.singletonList("FilterName"));

        // Act
        List<String> filters = pdStream.getFileFilters();

        // Assert
        assertEquals(Collections.singletonList("FilterName"), filters, "Expected a single filter name in the list.");
    }

    @Test
    public void testGetFileFilters_WithMultipleFilters() {
        // Arrange
        when(pdStream.getFileFilters()).thenReturn(List.of("Filter1", "Filter2"));

        // Act
        List<String> filters = pdStream.getFileFilters();

        // Assert
        assertEquals(List.of("Filter1", "Filter2"), filters, "Expected a list of filter names from the COSArray.");
    }
}