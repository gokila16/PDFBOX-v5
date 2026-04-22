package org.apache.pdfbox.pdmodel.graphics.image;

import java.io.IOException;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDInlineImage_getColorSpace_Test {

    @Test
    void getColorSpaceReturnsExplicitColorSpace() throws IOException {
        // Setup:
        COSDictionary parameters = new COSDictionary();
        COSName colorSpaceName = COSName.DEVICERGB;
        parameters.setItem(COSName.CS, colorSpaceName);
        byte[] imageData = new byte[0]; // Use byte array directly
        PDInlineImage inlineImage = new PDInlineImage(parameters, imageData, (PDResources) null);

        // Method calls:
        PDColorSpace resultColorSpace = inlineImage.getColorSpace();
        PDColorSpace expectedColorSpace = PDColorSpace.create(colorSpaceName, (PDResources) null, false);

        // Assertions:
        Assertions.assertNotNull(resultColorSpace);
        // PDColorSpace.create for DeviceRGB returns the singleton instance
        Assertions.assertSame(expectedColorSpace, resultColorSpace);
    }

    @Test
    void getColorSpaceReturnsDeviceGrayForStencilWithoutExplicitColorSpace() throws IOException {
        // Setup:
        COSDictionary parameters = new COSDictionary();
        // The original test incorrectly used SMASK. For isStencil() to return true, IMASK should be set.
        parameters.setBoolean(COSName.IMASK, true); 
        byte[] imageData = new byte[0]; // Use byte array directly
        PDInlineImage inlineImage = new PDInlineImage(parameters, imageData, (PDResources) null);

        // Method calls:
        PDColorSpace resultColorSpace = inlineImage.getColorSpace();

        // Assertions:
        Assertions.assertNotNull(resultColorSpace);
        Assertions.assertSame(PDDeviceGray.INSTANCE, resultColorSpace);
    }

    @Test
    void getColorSpaceThrowsIOExceptionWhenNoColorSpaceAndNotStencil() throws Exception {
        // Setup:
        COSDictionary parameters = new COSDictionary(); // No CS, no SMask/IMask
        byte[] imageData = new byte[0]; // Use byte array directly
        PDInlineImage inlineImage;
        try {
            inlineImage = new PDInlineImage(parameters, imageData, (PDResources) null);
        } catch (IOException e) {
            Assertions.fail("Test setup failed: " + e.getMessage());
            return;
        }

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> inlineImage.getColorSpace());
    }
}