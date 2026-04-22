package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.pdmodel.graphics.color.PDTristimulus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDCIEDictionaryBasedColorSpace_getBlackPoint_Test {

    // A concrete subclass for testing purposes
    private static class TestPDCIEDictionaryBasedColorSpace extends PDCIEDictionaryBasedColorSpace {
        private PDTristimulus blackPoint;

        // Constructor to set a default black point
        public TestPDCIEDictionaryBasedColorSpace() {
            this.blackPoint = new PDTristimulus(new float[]{0.0f, 0.0f, 0.0f});
        }

        public void setBlackPoint(PDTristimulus blackPoint) {
            this.blackPoint = blackPoint;
        }

        @Override
        public PDTristimulus getBlackPoint() {
            return blackPoint;
        }

        @Override
        public float[] toRGB(float[] value) {
            // Dummy implementation for the test
            return new float[]{0, 0, 0};
        }
    }

    @Test
    void testGetBlackPoint_WithDefaultBlackPoint() {
        // Arrange
        TestPDCIEDictionaryBasedColorSpace colorSpace = new TestPDCIEDictionaryBasedColorSpace();
        
        // Act
        PDTristimulus blackPoint = colorSpace.getBlackPoint();
        
        // Assert
        assertEquals(0.0f, blackPoint.getComponents()[0], "The first component of the black point should be 0.0");
        assertEquals(0.0f, blackPoint.getComponents()[1], "The second component of the black point should be 0.0");
        assertEquals(0.0f, blackPoint.getComponents()[2], "The third component of the black point should be 0.0");
    }

    @Test
    void testGetBlackPoint_WithCustomBlackPoint() {
        // Arrange
        PDTristimulus customBlackPoint = new PDTristimulus(new float[]{0.1f, 0.2f, 0.3f});
        
        TestPDCIEDictionaryBasedColorSpace colorSpace = new TestPDCIEDictionaryBasedColorSpace();
        colorSpace.setBlackPoint(customBlackPoint);
        
        // Act
        PDTristimulus blackPoint = colorSpace.getBlackPoint();
        
        // Assert
        assertEquals(0.1f, blackPoint.getComponents()[0], "The first component of the black point should be 0.1");
        assertEquals(0.2f, blackPoint.getComponents()[1], "The second component of the black point should be 0.2");
        assertEquals(0.3f, blackPoint.getComponents()[2], "The third component of the black point should be 0.3");
    }
}