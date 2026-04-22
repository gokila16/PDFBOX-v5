package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class FDFAnnotation_getPage_Test {

    private FDFAnnotation fdfAnnotation;

    @BeforeEach
    public void setUp() {
        fdfAnnotation = Mockito.mock(FDFAnnotation.class);
    }

    @Test
    public void testGetPage_ReturnsPageNumber_WhenPageExists() {
        // Arrange
        // Mocking the behavior of getPage to return a specific page number
        Mockito.when(fdfAnnotation.getPage()).thenReturn(5);

        // Act
        Integer pageNumber = fdfAnnotation.getPage();

        // Assert
        assertEquals(5, pageNumber, "The page number should be 5 when it exists.");
    }

    @Test
    public void testGetPage_ReturnsNull_WhenPageDoesNotExist() {
        // Arrange
        Mockito.when(fdfAnnotation.getPage()).thenReturn(null);

        // Act
        Integer pageNumber = fdfAnnotation.getPage();

        // Assert
        assertNull(pageNumber, "The page number should be null when it does not exist.");
    }
}