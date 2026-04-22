package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;
import org.apache.pdfbox.cos.COSString;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSInteger;

public class PDIndexed_toRGB_Test {

    @Test
    void testToRGB_IllegalArgumentException_EmptyArray() throws IOException {
        // Scenario: Verifies that calling toRGB with an empty float[] array throws an IllegalArgumentException.
        // Covers branches: Branch 1 (taken)
        // Setup:
        // Initialize PDIndexed with a valid lookup table to prevent NullPointerException
        int hival = 255;
        byte[] lookupBytes = new byte[(hival + 1) * 3];
        for (int i = 0; i <= hival; i++) {
            lookupBytes[i * 3] = (byte) i;
            lookupBytes[i * 3 + 1] = (byte) i;
            lookupBytes[i * 3 + 2] = (byte) i;
        }
        COSString lookup = new COSString(lookupBytes);
        COSArray indexedArray = new COSArray();
        indexedArray.add(COSName.INDEXED);
        indexedArray.add(PDDeviceRGB.INSTANCE.getCOSObject());
        indexedArray.add(COSInteger.get(hival));
        indexedArray.add(lookup);
        PDIndexed instance = new PDIndexed(indexedArray);
        float[] value = new float[0];
        // Method calls:
        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.toRGB(value));
    }

    @Test
    void testToRGB_IllegalArgumentException_TwoElementArray() throws IOException {
        // Scenario: Verifies that calling toRGB with a float[] array of length 2 throws an IllegalArgumentException.
        // Covers branches: Branch 1 (taken)
        // Setup:
        // Initialize PDIndexed with a valid lookup table to prevent NullPointerException
        int hival = 255;
        byte[] lookupBytes = new byte[(hival + 1) * 3];
        for (int i = 0; i <= hival; i++) {
            lookupBytes[i * 3] = (byte) i;
            lookupBytes[i * 3 + 1] = (byte) i;
            lookupBytes[i * 3 + 2] = (byte) i;
        }
        COSString lookup = new COSString(lookupBytes);
        COSArray indexedArray = new COSArray();
        indexedArray.add(COSName.INDEXED);
        indexedArray.add(PDDeviceRGB.INSTANCE.getCOSObject());
        indexedArray.add(COSInteger.get(hival));
        indexedArray.add(lookup);
        PDIndexed instance = new PDIndexed(indexedArray);
        float[] value = new float[2];
        value[0] = 1.0f;
        value[1] = 2.0f;
        // Method calls:
        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.toRGB(value));
    }

    @Test
    void testToRGB_NegativeValueClampedToZero() throws IOException {
        // Scenario: Verifies that a negative input value (e.g., -1.0f) is clamped to 0 before lookup, and the correct RGB value for index 0 is returned.
        // Covers branches: Branch 1 (not taken), Branch 2 (taken), Branch 3 (not taken)
        // Setup:
        // Initialize PDIndexed with a valid lookup table to prevent NullPointerException
        int hival = 255;
        byte[] lookupBytes = new byte[(hival + 1) * 3];
        for (int i = 0; i <= hival; i++) {
            lookupBytes[i * 3] = (byte) i;
            lookupBytes[i * 3 + 1] = (byte) i;
            lookupBytes[i * 3 + 2] = (byte) i;
        }
        COSString lookup = new COSString(lookupBytes);
        COSArray indexedArray = new COSArray();
        indexedArray.add(COSName.INDEXED);
        indexedArray.add(PDDeviceRGB.INSTANCE.getCOSObject());
        indexedArray.add(COSInteger.get(hival));
        indexedArray.add(lookup);
        PDIndexed instance = new PDIndexed(indexedArray);
        float[] value = new float[1];
        value[0] = -1.0f;
        // Method calls:
        float[] result = instance.toRGB(value);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.length);
        // Assuming PDIndexed's internal rgbColorTable[0] maps to {0,0,0} and actualMaxIndex >= 0
        Assertions.assertEquals(0f / 255f, result[0], 0.0001f);
        Assertions.assertEquals(0f / 255f, result[1], 0.0001f);
        Assertions.assertEquals(0f / 255f, result[2], 0.0001f);
    }

    @Test
    void testToRGB_ZeroValue() throws IOException {
        // Scenario: Verifies that an input value of 0.0f correctly maps to index 0 and returns the corresponding RGB value.
        // Covers branches: Branch 1 (not taken), Branch 2 (not taken), Branch 3 (not taken)
        // Setup:
        // Initialize PDIndexed with a valid lookup table to prevent NullPointerException
        int hival = 255;
        byte[] lookupBytes = new byte[(hival + 1) * 3];
        for (int i = 0; i <= hival; i++) {
            lookupBytes[i * 3] = (byte) i;
            lookupBytes[i * 3 + 1] = (byte) i;
            lookupBytes[i * 3 + 2] = (byte) i;
        }
        COSString lookup = new COSString(lookupBytes);
        COSArray indexedArray = new COSArray();
        indexedArray.add(COSName.INDEXED);
        indexedArray.add(PDDeviceRGB.INSTANCE.getCOSObject());
        indexedArray.add(COSInteger.get(hival));
        indexedArray.add(lookup);
        PDIndexed instance = new PDIndexed(indexedArray);
        float[] value = new float[1];
        value[0] = 0.0f;
        // Method calls:
        float[] result = instance.toRGB(value);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.length);
        // Assuming PDIndexed's internal rgbColorTable[0] maps to {0,0,0} and actualMaxIndex >= 0
        Assertions.assertEquals(0f / 255f, result[0], 0.0001f);
        Assertions.assertEquals(0f / 255f, result[1], 0.0001f);
        Assertions.assertEquals(0f / 255f, result[2], 0.0001f);
    }

    @Test
    void testToRGB_MidRangeValue() throws IOException {
        // Scenario: Verifies that a mid-range input value (e.g., 128.0f) correctly maps to index 128 and returns the corresponding RGB value.
        // Covers branches: Branch 1 (not taken), Branch 2 (not taken), Branch 3 (not taken)
        // Setup:
        // Initialize PDIndexed with a valid lookup table to prevent NullPointerException
        int hival = 255;
        byte[] lookupBytes = new byte[(hival + 1) * 3];
        for (int i = 0; i <= hival; i++) {
            lookupBytes[i * 3] = (byte) i;
            lookupBytes[i * 3 + 1] = (byte) i;
            lookupBytes[i * 3 + 2] = (byte) i;
        }
        COSString lookup = new COSString(lookupBytes);
        COSArray indexedArray = new COSArray();
        indexedArray.add(COSName.INDEXED);
        indexedArray.add(PDDeviceRGB.INSTANCE.getCOSObject());
        indexedArray.add(COSInteger.get(hival));
        indexedArray.add(lookup);
        PDIndexed instance = new PDIndexed(indexedArray);
        float[] value = new float[1];
        value[0] = 128.0f;
        // Method calls:
        float[] result = instance.toRGB(value);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.length);
        // Assuming PDIndexed's internal rgbColorTable[128] maps to {128,128,128} and actualMaxIndex >= 128
        Assertions.assertEquals(128f / 255f, result[0], 0.0001f);
        Assertions.assertEquals(128f / 255f, result[1], 0.0001f);
        Assertions.assertEquals(128f / 255f, result[2], 0.0001f);
    }

    @Test
    void testToRGB_MaxValue() throws IOException {
        // Scenario: Verifies that an input value equal to actualMaxIndex (e.g., 255.0f) correctly maps to actualMaxIndex and returns the corresponding RGB value.
        // Covers branches: Branch 1 (not taken), Branch 2 (not taken), Branch 3 (not taken)
        // Setup:
        // Initialize PDIndexed with a valid lookup table to prevent NullPointerException
        int hival = 255;
        byte[] lookupBytes = new byte[(hival + 1) * 3];
        for (int i = 0; i <= hival; i++) {
            lookupBytes[i * 3] = (byte) i;
            lookupBytes[i * 3 + 1] = (byte) i;
            lookupBytes[i * 3 + 2] = (byte) i;
        }
        COSString lookup = new COSString(lookupBytes);
        COSArray indexedArray = new COSArray();
        indexedArray.add(COSName.INDEXED);
        indexedArray.add(PDDeviceRGB.INSTANCE.getCOSObject());
        indexedArray.add(COSInteger.get(hival));
        indexedArray.add(lookup);
        PDIndexed instance = new PDIndexed(indexedArray);
        float[] value = new float[1];
        value[0] = 255.0f;
        // Method calls:
        float[] result = instance.toRGB(value);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.length);
        // Assuming PDIndexed's internal rgbColorTable[255] maps to {255,255,255} and actualMaxIndex = 255
        Assertions.assertEquals(255f / 255f, result[0], 0.0001f);
        Assertions.assertEquals(255f / 255f, result[1], 0.0001f);
        Assertions.assertEquals(255f / 255f, result[2], 0.0001f);
    }

    @Test
    void testToRGB_ValueExceedsMaxClampedToMax() throws IOException {
        // Scenario: Verifies that an input value exceeding actualMaxIndex (e.g., 256.0f) is clamped to actualMaxIndex before lookup, and the correct RGB value for actualMaxIndex is returned.
        // Covers branches: Branch 1 (not taken), Branch 2 (not taken), Branch 3 (taken)
        // Setup:
        // Initialize PDIndexed with a valid lookup table to prevent NullPointerException
        int hival = 255;
        byte[] lookupBytes = new byte[(hival + 1) * 3];
        for (int i = 0; i <= hival; i++) {
            lookupBytes[i * 3] = (byte) i;
            lookupBytes[i * 3 + 1] = (byte) i;
            lookupBytes[i * 3 + 2] = (byte) i;
        }
        COSString lookup = new COSString(lookupBytes);
        COSArray indexedArray = new COSArray();
        indexedArray.add(COSName.INDEXED);
        indexedArray.add(PDDeviceRGB.INSTANCE.getCOSObject());
        indexedArray.add(COSInteger.get(hival));
        indexedArray.add(lookup);
        PDIndexed instance = new PDIndexed(indexedArray);
        float[] value = new float[1];
        value[0] = 256.0f;
        // Method calls:
        float[] result = instance.toRGB(value);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.length);
        // Assuming PDIndexed's internal rgbColorTable[255] maps to {255,255,255} and actualMaxIndex = 255
        Assertions.assertEquals(255f / 255f, result[0], 0.0001f);
        Assertions.assertEquals(255f / 255f, result[1], 0.0001f);
        Assertions.assertEquals(255f / 255f, result[2], 0.0001f);
    }
}