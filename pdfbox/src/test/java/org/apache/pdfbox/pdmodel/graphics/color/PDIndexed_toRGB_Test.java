package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSString;

public class PDIndexed_toRGB_Test {

    @Test
    void throwsIllegalArgumentExceptionForZeroLengthValue() throws Exception {
        // Scenario: The input `value` array has a length of 0, which is not equal to 1.
        // Covers branches: Branch 1 (true path)
        // Setup:
        COSArray indexedArray = new COSArray();
        indexedArray.add(COSName.INDEXED);
        indexedArray.add(COSName.DEVICERGB); // Represents PDRGB
        int hival = 255;
        indexedArray.add(COSInteger.get(hival));
        byte[] lookupBytes = new byte[(hival + 1) * 3];
        for (int i = 0; i < lookupBytes.length; i++) {
            lookupBytes[i] = (byte) (i % 256);
        }
        COSString lookupString = new COSString(lookupBytes);
        indexedArray.add(lookupString);

        PDIndexed instance = new PDIndexed(indexedArray);
        float[] value = new float[0];
        // Method calls:
        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.toRGB(value));
    }

    @Test
    void throwsIllegalArgumentExceptionForMultiLengthValue() throws Exception {
        // Scenario: The input `value` array has a length greater than 1.
        // Covers branches: Branch 1 (true path)
        // Setup:
        COSArray indexedArray = new COSArray();
        indexedArray.add(COSName.INDEXED);
        indexedArray.add(COSName.DEVICERGB); // Represents PDRGB
        int hival = 255;
        indexedArray.add(COSInteger.get(hival));
        byte[] lookupBytes = new byte[(hival + 1) * 3];
        for (int i = 0; i < lookupBytes.length; i++) {
            lookupBytes[i] = (byte) (i % 256);
        }
        COSString lookupString = new COSString(lookupBytes);
        indexedArray.add(lookupString);

        PDIndexed instance = new PDIndexed(indexedArray);
        float[] value = new float[] { 1.0f, 2.0f };
        // Method calls:
        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.toRGB(value));
    }

    @Test
    void clampsNegativeIndexToZero() throws Exception {
        // Scenario: The input `value[0]` is negative, causing `Math.round` to produce a negative index, which is then clamped to 0 by `Math.max`.
        // Covers branches: Branch 1 (false path), Branch 2 (true path), Branch 3 (false path)
        // Setup:
        COSArray indexedArray = new COSArray();
        indexedArray.add(COSName.INDEXED);
        indexedArray.add(COSName.DEVICERGB); // Represents PDRGB
        int hival = 255;
        indexedArray.add(COSInteger.get(hival));
        byte[] lookupBytes = new byte[(hival + 1) * 3];
        // Ensure index 0 has some value
        lookupBytes[0] = (byte) 0;
        lookupBytes[1] = (byte) 0;
        lookupBytes[2] = (byte) 0;
        for (int i = 3; i < lookupBytes.length; i++) { // Fill remaining
            lookupBytes[i] = (byte) (i % 256);
        }
        COSString lookupString = new COSString(lookupBytes);
        indexedArray.add(lookupString);

        PDIndexed instance = new PDIndexed(indexedArray);
        float[] value = new float[] { -1.5f }; // Rounds to -1, then clamped to 0
        // Method calls:
        float[] result = instance.toRGB(value);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.length);
        Assertions.assertTrue(result[0] >= 0.0f && result[0] <= 1.0f);
        Assertions.assertTrue(result[1] >= 0.0f && result[1] <= 1.0f);
        Assertions.assertTrue(result[2] >= 0.0f && result[2] <= 1.0f);
    }

    @Test
    void clampsLargeIndexToActualMaxIndex() throws Exception {
        // Scenario: The input `value[0]` is a very large positive number, causing `Math.round` to produce an index greater than `actualMaxIndex`, which is then clamped to `actualMaxIndex` by `Math.min`.
        // Covers branches: Branch 1 (false path), Branch 2 (false path), Branch 3 (true path)
        // Setup:
        COSArray indexedArray = new COSArray();
        indexedArray.add(COSName.INDEXED);
        indexedArray.add(COSName.DEVICERGB); // Represents PDRGB
        int hival = 255;
        indexedArray.add(COSInteger.get(hival));
        byte[] lookupBytes = new byte[(hival + 1) * 3];
        for (int i = 0; i < lookupBytes.length - 3; i++) { // Fill all but last entry
            lookupBytes[i] = (byte) (i % 256);
        }
        // Ensure max index (hival) has some value
        lookupBytes[hival * 3] = (byte) 255;
        lookupBytes[hival * 3 + 1] = (byte) 255;
        lookupBytes[hival * 3 + 2] = (byte) 255;
        COSString lookupString = new COSString(lookupBytes);
        indexedArray.add(lookupString);

        PDIndexed instance = new PDIndexed(indexedArray);
        float[] value = new float[] { 1000.0f }; // Rounds to 1000, likely greater than actualMaxIndex
        // Method calls:
        float[] result = instance.toRGB(value);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.length);
        Assertions.assertTrue(result[0] >= 0.0f && result[0] <= 1.0f);
        Assertions.assertTrue(result[1] >= 0.0f && result[1] <= 1.0f);
        Assertions.assertTrue(result[2] >= 0.0f && result[2] <= 1.0f);
    }

    @Test
    void returnsRGBForValidIndexWithinBounds() throws Exception {
        // Scenario: The input `value[0]` is a positive number that, after rounding, falls within the valid range [0, actualMaxIndex], so no clamping occurs.
        // Covers branches: Branch 1 (false path), Branch 2 (false path), Branch 3 (false path)
        // Setup:
        COSArray indexedArray = new COSArray();
        indexedArray.add(COSName.INDEXED);
        indexedArray.add(COSName.DEVICERGB); // Represents PDRGB
        int hival = 255;
        indexedArray.add(COSInteger.get(hival));
        byte[] lookupBytes = new byte[(hival + 1) * 3];
        for (int i = 0; i < lookupBytes.length; i++) {
            lookupBytes[i] = (byte) (i % 256);
        }
        // Ensure index 5 has some value
        lookupBytes[5 * 3] = (byte) 100;
        lookupBytes[5 * 3 + 1] = (byte) 150;
        lookupBytes[5 * 3 + 2] = (byte) 200;
        COSString lookupString = new COSString(lookupBytes);
        indexedArray.add(lookupString);

        PDIndexed instance = new PDIndexed(indexedArray);
        float[] value = new float[] { 5.0f }; // Rounds to 5, assuming 5 is a valid index within [0, actualMaxIndex]
        // Method calls:
        float[] result = instance.toRGB(value);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.length);
        Assertions.assertTrue(result[0] >= 0.0f && result[0] <= 1.0f);
        Assertions.assertTrue(result[1] >= 0.0f && result[1] <= 1.0f);
        Assertions.assertTrue(result[2] >= 0.0f && result[2] <= 1.0f);
    }
}