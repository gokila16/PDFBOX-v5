package org.apache.pdfbox.pdmodel.interactive.annotation;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSFloat; // Use COSFloat instead of COSNumber
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationInk;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class PDAnnotationInk_getInkList_Test {

    private PDAnnotationInk pdAnnotationInk;

    @BeforeEach
    public void setUp() {
        pdAnnotationInk = Mockito.mock(PDAnnotationInk.class);
    }

    @Test
    public void testGetInkList_WithValidInkList() {
        // Arrange
        COSArray inkListArray = new COSArray();
        COSArray path1 = new COSArray();
        path1.add(new COSFloat(1.0f)); // Use COSFloat
        path1.add(new COSFloat(2.0f)); // Use COSFloat
        COSArray path2 = new COSArray();
        path2.add(new COSFloat(3.0f)); // Use COSFloat
        path2.add(new COSFloat(4.0f)); // Use COSFloat
        inkListArray.add(path1);
        inkListArray.add(path2);

        Mockito.when(pdAnnotationInk.getCOSObject()).thenReturn(Mockito.mock(COSBase.class));
        Mockito.when(pdAnnotationInk.getCOSObject().getCOSArray(COSName.INKLIST)).thenReturn(inkListArray);

        // Act
        float[][] result = pdAnnotationInk.getInkList();

        // Assert
        float[][] expected = {
            {1.0f, 2.0f},
            {3.0f, 4.0f}
        };
        assertArrayEquals(expected, result);
    }

    @Test
    public void testGetInkList_WithEmptyInkList() {
        // Arrange
        COSArray inkListArray = new COSArray();
        Mockito.when(pdAnnotationInk.getCOSObject()).thenReturn(Mockito.mock(COSBase.class));
        Mockito.when(pdAnnotationInk.getCOSObject().getCOSArray(COSName.INKLIST)).thenReturn(inkListArray);

        // Act
        float[][] result = pdAnnotationInk.getInkList();

        // Assert
        float[][] expected = new float[0][0];
        assertArrayEquals(expected, result);
    }

    @Test
    public void testGetInkList_WithNullInkList() {
        // Arrange
        Mockito.when(pdAnnotationInk.getCOSObject()).thenReturn(Mockito.mock(COSBase.class));
        Mockito.when(pdAnnotationInk.getCOSObject().getCOSArray(COSName.INKLIST)).thenReturn(null);

        // Act
        float[][] result = pdAnnotationInk.getInkList();

        // Assert
        float[][] expected = new float[0][0];
        assertArrayEquals(expected, result);
    }
}