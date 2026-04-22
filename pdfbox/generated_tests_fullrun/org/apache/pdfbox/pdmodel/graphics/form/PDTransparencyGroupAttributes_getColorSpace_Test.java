package org.apache.pdfbox.pdmodel.graphics.form;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDTransparencyGroupAttributes_getColorSpace_Test {

    @Test
    void getColorSpace_colorSpaceInitiallyNull_dictionaryContainsCS_createsAndReturnsColorSpace() throws IOException {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.CS, COSName.DEVICERGB); // A valid COSBase for a color space
        PDTransparencyGroupAttributes instance = new PDTransparencyGroupAttributes(dictionary);
        PDResources resources = new PDResources();

        // Method calls
        PDColorSpace result = instance.getColorSpace(resources);

        // Assertions
        assertNotNull(result);
        // The internal colorSpace field should now be set. Calling again should return the same instance.
        PDColorSpace secondResult = instance.getColorSpace(resources);
        assertSame(result, secondResult);
    }

    @Test
    void getColorSpace_colorSpaceInitiallyNull_dictionaryContainsCS_resourcesNull_createsAndReturnsColorSpace() throws IOException {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.CS, COSName.DEVICERGB); // A valid COSBase for a color space
        PDTransparencyGroupAttributes instance = new PDTransparencyGroupAttributes(dictionary);
        PDResources resources = null; // resources is null

        // Method calls
        PDColorSpace result = instance.getColorSpace(resources);

        // Assertions
        assertNotNull(result);
        // The internal colorSpace field should now be set. Calling again should return the same instance.
        PDColorSpace secondResult = instance.getColorSpace(resources);
        assertSame(result, secondResult);
    }
}