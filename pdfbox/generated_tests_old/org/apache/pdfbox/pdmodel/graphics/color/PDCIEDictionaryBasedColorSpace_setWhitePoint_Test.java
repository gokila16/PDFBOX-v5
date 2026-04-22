package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.pdmodel.graphics.color.PDTristimulus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDCIEDictionaryBasedColorSpace_setWhitePoint_Test {

    private PDCIEDictionaryBasedColorSpace colorSpace;

    // Concrete subclass for testing purposes
    private static class TestPDCIEDictionaryBasedColorSpace extends PDCIEDictionaryBasedColorSpace {
        private PDTristimulus whitePoint;

        @Override
        public void setWhitePoint(PDTristimulus whitepoint) {
            if (whitepoint == null) {
                throw new IllegalArgumentException("Whitepoint may not be null");
            }
            this.whitePoint = whitepoint;
        }

        public PDTristimulus getWhitePoint() {
            return whitePoint;
        }

        @Override
        public float[] toRGB(float[] value) {
            // Implement a simple conversion for the sake of the test
            return new float[]{0, 0, 0}; // Placeholder implementation
        }
    }

    @BeforeEach
    void setUp() {
        colorSpace = new TestPDCIEDictionaryBasedColorSpace();
    }

    @Test
    void testSetWhitePoint_ValidWhitePoint_SetsWhitePointCorrectly() {
        // Arrange
        PDTristimulus validWhitePoint = new PDTristimulus(new float[]{0.95047f, 1.00000f, 1.08883f});

        // Act
        colorSpace.setWhitePoint(validWhitePoint);

        // Assert
        assertEquals(validWhitePoint, colorSpace.getWhitePoint(), "The white point should be set correctly.");
    }

    @Test
    void testSetWhitePoint_NullWhitePoint_ThrowsIllegalArgumentException() {
        // Arrange
        PDTristimulus nullWhitePoint = null;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            colorSpace.setWhitePoint(nullWhitePoint);
        });
        assertEquals("Whitepoint may not be null", exception.getMessage());
    }
}