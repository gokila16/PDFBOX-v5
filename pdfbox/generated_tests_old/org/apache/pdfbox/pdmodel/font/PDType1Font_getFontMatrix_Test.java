package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

class PDType1Font_getFontMatrix_Test {

    private PDType1Font pdType1Font;

    @Mock
    private GenericFont mockGenericFont;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        pdType1Font = new PDType1Font(mockGenericFont);
    }

    @Test
    void testGetFontMatrix_WithCustomMatrix() throws IOException {
        // Arrange
        List<Number> customMatrixValues = Arrays.asList(1.0, 0.0, 0.0, 1.0, 0.0, 0.0);
        when(mockGenericFont.getFontMatrix()).thenReturn(customMatrixValues);

        // Act
        Matrix resultMatrix = pdType1Font.getFontMatrix();

        // Assert
        assertEquals(1.0f, resultMatrix.getA(), "Matrix A value should be 1.0");
        assertEquals(0.0f, resultMatrix.getB(), "Matrix B value should be 0.0");
        assertEquals(0.0f, resultMatrix.getC(), "Matrix C value should be 0.0");
        assertEquals(1.0f, resultMatrix.getD(), "Matrix D value should be 1.0");
        assertEquals(0.0f, resultMatrix.getE(), "Matrix E value should be 0.0");
        assertEquals(0.0f, resultMatrix.getF(), "Matrix F value should be 0.0");
    }

    @Test
    void testGetFontMatrix_WithNullMatrix() throws IOException {
        // Arrange
        when(mockGenericFont.getFontMatrix()).thenThrow(new IOException("Font matrix not available"));

        // Act
        Matrix resultMatrix = pdType1Font.getFontMatrix();

        // Assert
        // Assuming that the default matrix is the identity matrix (1, 0, 0, 1, 0, 0)
        Matrix defaultMatrix = new Matrix(1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f);
        assertEquals(defaultMatrix, resultMatrix, "Should return the default font matrix when an exception occurs");
    }

    @Test
    void testGetFontMatrix_WithInvalidMatrixSize() throws IOException {
        // Arrange
        List<Number> invalidMatrixValues = Arrays.asList(1.0, 0.0, 0.0); // Less than 6 values
        when(mockGenericFont.getFontMatrix()).thenReturn(invalidMatrixValues);

        // Act
        Matrix resultMatrix = pdType1Font.getFontMatrix();

        // Assert
        // Assuming that the default matrix is the identity matrix (1, 0, 0, 1, 0, 0)
        Matrix defaultMatrix = new Matrix(1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f);
        assertEquals(defaultMatrix, resultMatrix, "Should return the default font matrix when the matrix size is invalid");
    }
}