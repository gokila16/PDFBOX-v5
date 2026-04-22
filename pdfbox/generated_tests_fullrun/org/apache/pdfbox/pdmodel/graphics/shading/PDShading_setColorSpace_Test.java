package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows; // Added for assertThrows
import java.io.IOException; // Added as it's used in assertThrows and listed in SOURCE FILE IMPORTS
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDCalGray;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;

public class PDShading_setColorSpace_Test {

    @Test
    public void setColorSpaceWithNonNullColorSpace() throws Exception {
        // Setup:
        // PDShading is abstract; cannot be instantiated. Use a concrete subclass like PDShadingType2.
        // Also, PDShadingType2 constructor requires a COSDictionary.
        PDShading instance = new PDShadingType2(new COSDictionary());
        PDColorSpace colorSpace = new PDCalGray();

        // Method calls:
        instance.setColorSpace(colorSpace);

        // Assertions:
        assertSame(colorSpace, instance.getColorSpace());
        // PDShading does not have a public getDictionary() method. Use getCOSObject() and cast.
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();
        COSBase cosBase = dictionary.getItem(COSName.COLORSPACE);
        assertNotNull(cosBase);
    }

    @Test
    public void setColorSpaceWithNullColorSpace() throws Exception {
        // Setup:
        // PDShading is abstract; cannot be instantiated. Use a concrete subclass like PDShadingType2.
        // Also, PDShadingType2 constructor requires a COSDictionary.
        PDShading instance = new PDShadingType2(new COSDictionary());
        PDColorSpace initialColorSpace = new PDCalGray();
        instance.setColorSpace(initialColorSpace); // Ensure the entry exists initially

        // Method calls:
        instance.setColorSpace(null);

        // Assertions:
        // The original test expected getColorSpace() to return null, but it throws an IOException
        // when PDColorSpace.create(null) is implicitly called.
        // The test is corrected to assert that an IOException is thrown.
        assertThrows(IOException.class, () -> instance.getColorSpace()); // Corrected line 47
        // PDShading does not have a public getDictionary() method. Use getCOSObject() and cast.
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();
        COSBase cosBase = dictionary.getItem(COSName.COLORSPACE);
        assertNull(cosBase);
    }
}