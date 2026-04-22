package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Mock class for PDColorSpace since it's abstract
class MockPDColorSpace extends PDColorSpace {
    public MockPDColorSpace(int numComponents) {
        super(); // Call the no-argument constructor
    }

    @Override
    public float[] getComponents() {
        return new float[0]; // Implement as needed for your tests
    }

    @Override
    public java.awt.image.WritableRaster toRawImage(java.awt.image.WritableRaster raster) {
        // Provide a simple implementation for the abstract method
        return raster;
    }
}

class PDColor_getComponents_Test {

    @Test
    void testGetComponentsWithNullColorSpace() {
        // Arrange
        PDColor pdColor = new PDColor(new float[]{0.5f, 0.5f, 0.5f}, null); // Assuming constructor takes components and colorSpace

        // Act
        float[] components = pdColor.getComponents();

        // Assert
        assertArrayEquals(new float[]{0.5f, 0.5f, 0.5f}, components, "Components should match the original values when colorSpace is null.");
    }

    @Test
    void testGetComponentsWithValidColorSpace() {
        // Arrange
        MockPDColorSpace validColorSpace = new MockPDColorSpace(3); // Using the mock class
        PDColor pdColor = new PDColor(new float[]{0.1f, 0.2f, 0.3f}, validColorSpace);

        // Act
        float[] components = pdColor.getComponents();

        // Assert
        assertArrayEquals(new float[]{0.1f, 0.2f, 0.3f}, components, "Components should match the original values when colorSpace is valid.");
    }

    @Test
    void testGetComponentsWithInsufficientArraySize() {
        // Arrange
        MockPDColorSpace colorSpaceWithTwoComponents = new MockPDColorSpace(2); // Using the mock class
        PDColor pdColor = new PDColor(new float[]{0.1f, 0.2f, 0.3f}, colorSpaceWithTwoComponents);

        // Act
        float[] components = pdColor.getComponents();

        // Assert
        assertEquals(2, components.length, "The length of components should match the number of components in the color space.");
        assertArrayEquals(new float[]{0.1f, 0.2f}, new float[]{components[0], components[1]}, "The returned components should only include the first two values.");
    }
}