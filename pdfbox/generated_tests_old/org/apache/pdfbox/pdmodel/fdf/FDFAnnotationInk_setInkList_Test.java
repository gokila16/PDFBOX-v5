package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class FDFAnnotationInk_setInkList_Test {

    private FDFAnnotationInk fdfAnnotationInk;

    @BeforeEach
    void setUp() {
        fdfAnnotationInk = new FDFAnnotationInk();
    }

    @Test
    void testSetInkList_SinglePath() {
        // Arrange
        List<float[]> inkList = Arrays.asList(
                new float[]{10.0f, 20.0f, 30.0f, 40.0f}
        );

        // Act & Assert
        // Check that setting the ink list does not throw an exception
        assertDoesNotThrow(() -> fdfAnnotationInk.setInkList(inkList), "Setting ink list should not throw an exception.");
    }

    @Test
    void testSetInkList_MultiplePaths() {
        // Arrange
        List<float[]> inkList = Arrays.asList(
                new float[]{10.0f, 20.0f, 30.0f, 40.0f},
                new float[]{50.0f, 60.0f, 70.0f, 80.0f}
        );

        // Act & Assert
        // Check that setting the ink list does not throw an exception
        assertDoesNotThrow(() -> fdfAnnotationInk.setInkList(inkList), "Setting ink list should not throw an exception.");
    }
}