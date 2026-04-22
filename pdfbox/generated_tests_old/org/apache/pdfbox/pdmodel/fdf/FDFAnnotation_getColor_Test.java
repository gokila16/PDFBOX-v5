package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Color;

class FDFAnnotation_getColor_Test {

    private FDFAnnotation fdfAnnotation;

    @BeforeEach
    void setUp() {
        fdfAnnotation = Mockito.mock(FDFAnnotation.class);
    }

    @Test
    void testGetColor_WithValidRGBArray_ReturnsColor() {
        // Arrange
        float[] rgbValues = {0.5f, 0.25f, 0.75f};
        COSArray cosArray = Mockito.mock(COSArray.class);
        Mockito.when(cosArray.size()).thenReturn(3);
        Mockito.when(cosArray.get(0)).thenReturn(new COSNumberMock(rgbValues[0]));
        Mockito.when(cosArray.get(1)).thenReturn(new COSNumberMock(rgbValues[1]));
        Mockito.when(cosArray.get(2)).thenReturn(new COSNumberMock(rgbValues[2]));
        
        Mockito.when(fdfAnnotation.getCOSArray(COSName.C)).thenReturn(cosArray);

        // Act
        Color resultColor = fdfAnnotation.getColor();

        // Assert
        assertEquals(new Color(0.5f, 0.25f, 0.75f), resultColor);
    }

    @Test
    void testGetColor_WithNullArray_ReturnsNull() {
        // Arrange
        Mockito.when(fdfAnnotation.getCOSArray(COSName.C)).thenReturn(null);

        // Act
        Color resultColor = fdfAnnotation.getColor();

        // Assert
        assertNull(resultColor);
    }

    @Test
    void testGetColor_WithInsufficientRGBValues_ReturnsNull() {
        // Arrange
        COSArray cosArray = Mockito.mock(COSArray.class);
        Mockito.when(cosArray.size()).thenReturn(1);
        Mockito.when(cosArray.get(0)).thenReturn(new COSNumberMock(0.5f));
        Mockito.when(fdfAnnotation.getCOSArray(COSName.C)).thenReturn(cosArray);

        // Act
        Color resultColor = fdfAnnotation.getColor();

        // Assert
        assertNull(resultColor);
    }

    // Mock class for COSNumber since it is abstract
    private static class COSNumberMock extends org.apache.pdfbox.cos.COSNumber {
        private final float value;

        COSNumberMock(float value) {
            super(value); // Call to the constructor of the superclass
            this.value = value;
        }

        @Override
        public float floatValue() {
            return value;
        }

        @Override
        public int intValue() {
            return (int) value;
        }

        @Override
        public String toString() {
            return String.valueOf(value);
        }
    }
}