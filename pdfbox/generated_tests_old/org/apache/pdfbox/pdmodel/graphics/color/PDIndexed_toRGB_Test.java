package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.pdmodel.PDResources; // Assuming this is the correct import
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDIndexed_toRGB_Test {

    private PDIndexed colorModel;

    @BeforeEach
    void setUp() {
        // Initialize the PDIndexed object with a sample RGB color table and max index
        COSArray sampleRgbColorTable = new COSArray();
        sampleRgbColorTable.add(COSInteger.get(255)); // Red
        sampleRgbColorTable.add(COSInteger.get(0));   // Green
        sampleRgbColorTable.add(COSInteger.get(0));   // Blue
        sampleRgbColorTable.add(COSInteger.get(0));   // Red
        sampleRgbColorTable.add(COSInteger.get(255)); // Green
        sampleRgbColorTable.add(COSInteger.get(0));   // Blue
        sampleRgbColorTable.add(COSInteger.get(0));   // Red
        sampleRgbColorTable.add(COSInteger.get(0));   // Green
        sampleRgbColorTable.add(COSInteger.get(255)); // Blue
        sampleRgbColorTable.add(COSInteger.get(255)); // Red
        sampleRgbColorTable.add(COSInteger.get(255)); // Green
        sampleRgbColorTable.add(COSInteger.get(0));   // Blue

        int actualMaxIndex = 3; // Max index based on the number of colors defined
        PDResources resources = new PDResources(); // Create a PDResources object
        colorModel = new PDIndexed(resources, sampleRgbColorTable, actualMaxIndex); // Pass resources to the constructor
    }

    @Test
    void testToRGB_ValidIndex_ReturnsCorrectRGB() {
        float[] inputIndex = {1}; // Index for Green
        float[] expectedRGB = {0f, 1f, 0f}; // Expected RGB for Green

        float[] actualRGB = colorModel.toRGB(inputIndex);

        assertArrayEquals(expectedRGB, actualRGB, "The RGB values should match the expected values for the given index.");
    }

    @Test
    void testToRGB_IndexOutOfBounds_ReturnsClampedRGB() {
        float[] inputIndex = {5}; // Out of bounds index
        float[] expectedRGB = {1f, 1f, 0f}; // Expected RGB for Yellow (clamped to max index)

        float[] actualRGB = colorModel.toRGB(inputIndex);

        assertArrayEquals(expectedRGB, actualRGB, "The RGB values should be clamped to the maximum index.");
    }

    @Test
    void testToRGB_NegativeIndex_ReturnsClampedRGB() {
        float[] inputIndex = {-1}; // Negative index
        float[] expectedRGB = {1f, 1f, 0f}; // Expected RGB for Yellow (clamped to min index)

        float[] actualRGB = colorModel.toRGB(inputIndex);

        assertArrayEquals(expectedRGB, actualRGB, "The RGB values should be clamped to the minimum index.");
    }

    @Test
    void testToRGB_InvalidLength_ThrowsIllegalArgumentException() {
        float[] inputIndex = {1, 2}; // Invalid length

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            colorModel.toRGB(inputIndex);
        });

        assertEquals("Indexed color spaces must have one color value", exception.getMessage());
    }
}