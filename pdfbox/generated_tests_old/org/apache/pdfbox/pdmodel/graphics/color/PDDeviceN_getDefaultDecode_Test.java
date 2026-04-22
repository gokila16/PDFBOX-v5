package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class PDDeviceN_getDefaultDecode_Test {

    // Mock class to simulate the behavior of the class containing getDefaultDecode method
    static class MockPDDeviceN {
        private final int numberOfComponents;

        public MockPDDeviceN(int numberOfComponents) {
            this.numberOfComponents = numberOfComponents;
        }

        public int getNumberOfComponents() {
            return numberOfComponents;
        }

        public float[] getDefaultDecode(int bitsPerComponent) {
            int n = getNumberOfComponents();
            float[] decode = new float[n * 2];
            for (int i = 0; i < n; i++) {
                decode[i * 2 + 1] = 1;
            }
            return decode;
        }
    }

    @Test
    void testGetDefaultDecodeWithTwoComponents() {
        // Arrange
        MockPDDeviceN mockDevice = new MockPDDeviceN(2);
        int bitsPerComponent = 8; // Example value, not used in the method

        // Act
        float[] result = mockDevice.getDefaultDecode(bitsPerComponent);

        // Assert
        float[] expected = {0, 1, 0, 1}; // Expected output for 2 components
        assertArrayEquals(expected, result, "The default decode array should match the expected values for 2 components.");
    }

    @Test
    void testGetDefaultDecodeWithThreeComponents() {
        // Arrange
        MockPDDeviceN mockDevice = new MockPDDeviceN(3);
        int bitsPerComponent = 8; // Example value, not used in the method

        // Act
        float[] result = mockDevice.getDefaultDecode(bitsPerComponent);

        // Assert
        float[] expected = {0, 1, 0, 1, 0, 1}; // Expected output for 3 components
        assertArrayEquals(expected, result, "The default decode array should match the expected values for 3 components.");
    }

    @Test
    void testGetDefaultDecodeWithOneComponent() {
        // Arrange
        MockPDDeviceN mockDevice = new MockPDDeviceN(1);
        int bitsPerComponent = 8; // Example value, not used in the method

        // Act
        float[] result = mockDevice.getDefaultDecode(bitsPerComponent);

        // Assert
        float[] expected = {0, 1}; // Expected output for 1 component
        assertArrayEquals(expected, result, "The default decode array should match the expected values for 1 component.");
    }
}