package org.apache.pdfbox.pdmodel.graphics.color;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

// Assuming PDFunction and PDArray are part of the package or accessible
import org.apache.pdfbox.pdmodel.graphics.function.PDFunction; // Ensure this import is correct
import org.apache.pdfbox.pdmodel.graphics.function.PDArray; // Ensure this import is correct

class PDDeviceN_getTintTransform_Test {

    private PDDeviceN pdDeviceN;
    private PDFunction mockPDFunction;

    @BeforeEach
    void setUp() {
        pdDeviceN = new PDDeviceN();
        mockPDFunction = mock(PDFunction.class);
    }

    @Test
    void testGetTintTransform_WhenTintTransformIsNull_ShouldCreateAndReturnPDFunction() throws IOException {
        // Arrange
        PDArray mockArray = mock(PDArray.class);
        when(pdDeviceN.getArray()).thenReturn(mockArray);
        when(mockArray.getObject(anyInt())).thenReturn(mockPDFunction);

        // Act
        PDFunction result = pdDeviceN.getTintTransform();

        // Assert
        assertNotNull(result, "The tint transform function should not be null.");
        assertEquals(mockPDFunction, result, "The returned PDFunction should match the expected mock PDFunction.");
    }

    @Test
    void testGetTintTransform_WhenTintTransformIsAlreadyInitialized_ShouldReturnExistingPDFunction() throws IOException {
        // Arrange
        PDFunction existingFunction = mock(PDFunction.class);
        pdDeviceN.tintTransform = existingFunction; // Simulate that tintTransform is already initialized

        // Act
        PDFunction result = pdDeviceN.getTintTransform();

        // Assert
        assertNotNull(result, "The tint transform function should not be null.");
        assertEquals(existingFunction, result, "The returned PDFunction should match the existing initialized function.");
    }
}