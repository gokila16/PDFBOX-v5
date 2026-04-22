package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.DefaultResourceCache;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;

public class DefaultResourceCache_getColorSpace_Test {

    @Test
    void getColorSpace_keyNotFound() throws Exception {
        // Setup:
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(/* COSBase */null);

        // Method calls:
        PDColorSpace result = instance.getColorSpace(indirect);

        // Assertions:
        Assertions.assertEquals(null, result);
    }

    @Test
    void getColorSpace_keyFoundAndObjectAvailable() throws Exception {
        // Setup:
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(/* COSBase */null);
        PDColorSpace expectedColorSpace = PDDeviceRGB.INSTANCE;
        instance.putColorSpace(indirect, expectedColorSpace);

        // Method calls:
        PDColorSpace result = instance.getColorSpace(indirect);

        // Assertions:
        Assertions.assertSame(expectedColorSpace, result);
    }

    @Test
    void getColorSpace_keyFoundButObjectGarbageCollected() throws Exception {
        // Setup:
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(/* COSBase */null);
        instance.putColorSpace(indirect, (PDColorSpace) null); // Cache a null PDColorSpace to simulate SoftReference.get() returning null

        // Method calls:
        PDColorSpace result = instance.getColorSpace(indirect);

        // Assertions:
        Assertions.assertEquals(null, result);
    }
}