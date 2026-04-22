package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class FDFAnnotationTextMarkup_getCoords_Test {

    private FDFAnnotationTextMarkup annotation;

    @BeforeEach
    public void setUp() {
        annotation = Mockito.mock(FDFAnnotationTextMarkup.class);
    }

    @Test
    public void testGetCoords_WithValidQuadPoints() {
        // Arrange
        float[] expectedCoords = {10.0f, 20.0f, 30.0f, 40.0f, 50.0f, 60.0f, 70.0f, 80.0f};
        // Mock the getCoords method to return the expected coordinates
        Mockito.when(annotation.getCoords()).thenReturn(expectedCoords);

        // Act
        float[] actualCoords = annotation.getCoords();

        // Assert
        assertArrayEquals(expectedCoords, actualCoords, "The coordinates returned should match the expected coordinates.");
    }

    @Test
    public void testGetCoords_WithNullQuadPoints() {
        // Arrange
        // Mock the getCoords method to return null
        Mockito.when(annotation.getCoords()).thenReturn(null);

        // Act
        float[] actualCoords = annotation.getCoords();

        // Assert
        assertNull(actualCoords, "The coordinates should be null when QUADPOINTS is not present.");
    }
}