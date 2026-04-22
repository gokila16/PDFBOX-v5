package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSNumber;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

public class PDColor_getComponents_Test {

    @Test
    public void getComponentsWithNullColorSpaceAndEmptyComponents() throws Exception {
        // Setup:
        PDColor instance = new PDColor((COSArray)null, (PDColorSpace)null);

        // Method calls:
        float[] result = instance.getComponents();

        // Assertions:
        assertArrayEquals(new float[0], result, "Should return an empty float array.");
        assertNotSame(result, new float[0], "Should return a clone, not the internal array reference.");
    }

    @Test
    public void getComponentsWithPDPatternColorSpace() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSNumber.get(String.valueOf(0.1f)));
        cosArray.add(COSNumber.get(String.valueOf(0.2f)));
        PDColorSpace patternColorSpace = PDColorSpace.createPattern(null);
        PDColor instance = new PDColor(cosArray, patternColorSpace);

        // Method calls:
        float[] result = instance.getComponents();

        // Assertions:
        assertArrayEquals(new float[]{0.1f, 0.2f}, result, 0.001f, "Should return the correct components array.");
        assertNotSame(result, new float[]{0.1f, 0.2f}, "Should return a clone, not the internal array reference.");
    }

    @Test
    public void getComponentsWithNonPatternColorSpaceAndMatchingComponents() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSNumber.get(String.valueOf(0.1f)));
        cosArray.add(COSNumber.get(String.valueOf(0.2f)));
        cosArray.add(COSNumber.get(String.valueOf(0.3f)));
        PDColorSpace rgbColorSpace = PDColorSpace.createDeviceRGB(); // PDRGB has 3 components
        PDColor instance = new PDColor(cosArray, rgbColorSpace);

        // Method calls:
        float[] result = instance.getComponents();

        // Assertions:
        assertArrayEquals(new float[]{0.1f, 0.2f, 0.3f}, result, 0.001f, "Should return the correct components array.");
        assertNotSame(result, new float[]{0.1f, 0.2f, 0.3f}, "Should return a copy, not the internal array reference.");
    }

    @Test
    public void getComponentsWithNonPatternColorSpaceAndFewerComponents() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSNumber.get(String.valueOf(0.1f)));
        PDColorSpace rgbColorSpace = PDColorSpace.createDeviceRGB(); // PDRGB has 3 components
        PDColor instance = new PDColor(cosArray, rgbColorSpace);

        // Method calls:
        float[] result = instance.getComponents();

        // Assertions:
        assertArrayEquals(new float[]{0.1f, 0.0f, 0.0f}, result, 0.001f, "Should return a padded components array.");
        assertNotSame(result, new float[]{0.1f, 0.0f, 0.0f}, "Should return a copy, not the internal array reference.");
    }

    @Test
    public void getComponentsWithNonPatternColorSpaceAndMoreComponents() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSNumber.get(String.valueOf(0.1f)));
        cosArray.add(COSNumber.get(String.valueOf(0.2f)));
        cosArray.add(COSNumber.get(String.valueOf(0.3f)));
        cosArray.add(COSNumber.get(String.valueOf(0.4f)));
        PDColorSpace rgbColorSpace = PDColorSpace.createDeviceRGB(); // PDRGB has 3 components
        PDColor instance = new PDColor(cosArray, rgbColorSpace);

        // Method calls:
        float[] result = instance.getComponents();

        // Assertions:
        assertArrayEquals(new float[]{0.1f, 0.2f, 0.3f}, result, 0.001f, "Should return a truncated components array.");
        assertNotSame(result, new float[]{0.1f, 0.2f, 0.3f}, "Should return a copy, not the internal array reference.");
    }
}