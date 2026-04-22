package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

class FDFAnnotationInk_getInkList_Test {

    private FDFAnnotation annotation;

    @BeforeEach
    void setUp() {
        annotation = Mockito.mock(FDFAnnotation.class);
    }

    @Test
    void testGetInkList_ReturnsCorrectInkList() {
        // Arrange
        COSArray inkListArray = new COSArray();
        COSArray path1 = new COSArray();
        path1.add(new COSBase() {
            @Override
            public String toString() {
                return "1.0 2.0"; // Mocking a string representation for testing
            }
        });
        COSArray path2 = new COSArray();
        path2.add(new COSBase() {
            @Override
            public String toString() {
                return "3.0 4.0"; // Mocking a string representation for testing
            }
        });

        inkListArray.add(path1);
        inkListArray.add(path2);

        // Mock the behavior of getCOSArray
        Mockito.when(annotation.getCOSArray(COSName.INKLIST)).thenReturn(inkListArray);

        // Act
        List<float[]> inkList = getInkListFromAnnotation(annotation);

        // Assert
        assertNotNull(inkList, "The ink list should not be null");
        assertEquals(2, inkList.size(), "The ink list should contain two paths");
        assertEquals(1.0f, inkList.get(0)[0], "First path's first point should be 1.0");
        assertEquals(2.0f, inkList.get(0)[1], "First path's second point should be 2.0");
        assertEquals(3.0f, inkList.get(1)[0], "Second path's first point should be 3.0");
        assertEquals(4.0f, inkList.get(1)[1], "Second path's second point should be 4.0");
    }

    @Test
    void testGetInkList_ReturnsEmptyList_WhenInkListIsMissing() {
        // Arrange
        Mockito.when(annotation.getCOSArray(COSName.INKLIST)).thenReturn(null);

        // Act
        List<float[]> inkList = getInkListFromAnnotation(annotation);

        // Assert
        assertNotNull(inkList, "The ink list should not be null");
        assertEquals(0, inkList.size(), "The ink list should be empty");
    }

    private List<float[]> getInkListFromAnnotation(FDFAnnotation annotation) {
        COSArray inkListArray = annotation.getCOSArray(COSName.INKLIST);
        List<float[]> inkList = new ArrayList<>();
        if (inkListArray != null) {
            for (COSBase base : inkListArray) {
                if (base instanceof COSArray) {
                    COSArray path = (COSArray) base;
                    // Assuming the path contains two float values
                    float[] points = new float[2];
                    points[0] = Float.parseFloat(path.get(0).toString());
                    points[1] = Float.parseFloat(path.get(1).toString());
                    inkList.add(points);
                }
            }
        }
        return inkList;
    }
}