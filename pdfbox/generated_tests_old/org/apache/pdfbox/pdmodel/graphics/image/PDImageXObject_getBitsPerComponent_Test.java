package org.apache.pdfbox.pdmodel.graphics.image;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDImageXObject_getBitsPerComponent_Test {

    private TestPDImageXObject pdImageXObject;
    private COSStream mockCOSStream;

    @BeforeEach
    void setUp() {
        mockCOSStream = new MockCOSStream();
        pdImageXObject = new TestPDImageXObject(mockCOSStream);
    }

    @Test
    void testGetBitsPerComponent_WhenIsStencil_ReturnsOne() {
        // Arrange
        pdImageXObject.setStencil(true);

        // Act
        int bitsPerComponent = pdImageXObject.getBitsPerComponent();

        // Assert
        assertEquals(1, bitsPerComponent, "Expected bits per component to be 1 for stencil images.");
    }

    @Test
    void testGetBitsPerComponent_WhenNotStencil_ReturnsCorrectValue() {
        // Arrange
        pdImageXObject.setStencil(false);
        mockCOSStream.setBitsPerComponent(8);

        // Act
        int bitsPerComponent = pdImageXObject.getBitsPerComponent();

        // Assert
        assertEquals(8, bitsPerComponent, "Expected bits per component to be 8 for non-stencil images.");
    }

    // Test subclass of PDImageXObject
    private static class TestPDImageXObject extends PDImageXObject {
        private boolean isStencil;

        public TestPDImageXObject(COSStream cosStream) {
            super(cosStream);
        }

        public void setStencil(boolean isStencil) {
            this.isStencil = isStencil;
        }

        @Override
        public boolean isStencil() {
            return isStencil;
        }
    }

    // Mock class for COSStream
    private static class MockCOSStream extends COSStream {
        private int bitsPerComponent;

        public void setBitsPerComponent(int bitsPerComponent) {
            this.bitsPerComponent = bitsPerComponent;
        }

        @Override
        public int getInt(COSName key) {
            if (key.equals(COSName.BITS_PER_COMPONENT)) {
                return bitsPerComponent;
            }
            return super.getInt(key);
        }
    }
}