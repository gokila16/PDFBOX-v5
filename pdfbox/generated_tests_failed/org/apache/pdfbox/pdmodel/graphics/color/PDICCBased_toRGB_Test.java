package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.color.ColorSpace;
import java.awt.color.ICC_Profile;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDICCBased;

public class PDICCBased_toRGB_Test
{
    @Test
    void toRGB_isRGBTrue_returnsInputValue() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        ResourceCache resourceCache = document.getResourceCache(); // Corrected: Get ResourceCache from PDDocument
        ICC_Profile sRGBProfile = ICC_Profile.getInstance(ColorSpace.CS_sRGB);
        byte[] sRGBProfileData = sRGBProfile.getData();
        InputStream sRGBInputStream = new ByteArrayInputStream(sRGBProfileData);
        PDStream iccProfileStream = new PDStream(document, sRGBInputStream);
        
        COSStream cosStream = iccProfileStream.getCOSObject();
        COSArray iccBasedArray = new COSArray();
        iccBasedArray.add(COSName.ICCBASED);
        iccBasedArray.add(cosStream);
        PDICCBased cut = (PDICCBased) PDColorSpace.create(iccBasedArray, document); // Corrected: Use PDColorSpace.create factory method
        
        float[] inputValue = new float[]{0.1f, 0.2f, 0.3f};
        
        // Method calls:
        float[] result = cut.toRGB(inputValue);
        
        // Assertions:
        Assertions.assertArrayEquals(inputValue, result, 0.001f);
        Assertions.assertSame(inputValue, result);
        
        document.close();
    }

    @Test
    void toRGB_isRGBFalse_awtColorSpaceNotNull_convertsViaAWTColorSpace() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        ResourceCache resourceCache = document.getResourceCache(); // Corrected: Get ResourceCache from PDDocument
        ICC_Profile grayProfile = ICC_Profile.getInstance(ColorSpace.CS_GRAY);
        byte[] grayProfileData = grayProfile.getData();
        InputStream grayInputStream = new ByteArrayInputStream(grayProfileData);
        PDStream iccProfileStream = new PDStream(document, grayInputStream);

        COSStream cosStream = iccProfileStream.getCOSObject();
        COSArray iccBasedArray = new COSArray();
        iccBasedArray.add(COSName.ICCBASED);
        iccBasedArray.add(cosStream);
        PDICCBased cut = (PDICCBased) PDColorSpace.create(iccBasedArray, document); // Corrected: Use PDColorSpace.create factory method
        
        float[] inputValue = new float[]{-0.1f}; // Value outside [0,1] to test clamping
        float[] expectedClampedValue = new float[]{0.0f}; // -0.1f clamped to 0.0f
        ColorSpace grayAWTColorSpace = ColorSpace.getInstance(ColorSpace.CS_GRAY);
        float[] expectedRGB = grayAWTColorSpace.toRGB(expectedClampedValue);
        
        // Method calls:
        float[] result = cut.toRGB(inputValue);
        
        // Assertions:
        Assertions.assertArrayEquals(expectedRGB, result, 0.001f);

        document.close();
    }

    @Test
    void toRGB_isRGBFalse_awtColorSpaceNull_convertsViaAlternateColorSpace() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        ResourceCache resourceCache = document.getResourceCache(); // Corrected: Get ResourceCache from PDDocument
        
        // Create an alternate PDICCBased color space (sRGB)
        ICC_Profile alternateSrgbProfile = ICC_Profile.getInstance(ColorSpace.CS_sRGB);
        byte[] alternateSrgbProfileData = alternateSrgbProfile.getData();
        InputStream alternateSrgbInputStream = new ByteArrayInputStream(alternateSrgbProfileData);
        PDStream alternateIccProfileStream = new PDStream(document, alternateSrgbInputStream);
        
        COSStream alternateSrgbCosStream = alternateIccProfileStream.getCOSObject();
        COSArray alternateIccBasedArray = new COSArray();
        alternateIccBasedArray.add(COSName.ICCBASED);
        alternateIccBasedArray.add(alternateSrgbCosStream);
        // PDICCBased alternateColorSpace = new PDICCBased(alternateIccBasedArray); // Not directly used in constructor, but its COSArray representation is.

        // Create an invalid ICC profile stream to make awtColorSpace null
        InputStream invalidInputStream = new ByteArrayInputStream(new byte[]{1, 2, 3}); // Malformed data
        PDStream invalidIccProfileStream = new PDStream(document, invalidInputStream);
        
        COSStream invalidCosStream = invalidIccProfileStream.getCOSObject();
        
        // Construct the COSArray for 'cut' with an invalid profile and an alternate color space
        COSArray cutIccBasedArray = new COSArray();
        cutIccBasedArray.add(COSName.ICCBASED);
        cutIccBasedArray.add(invalidCosStream);
        cutIccBasedArray.add(alternateIccBasedArray); // Add the COSArray representing the alternate color space
        
        PDICCBased cut = (PDICCBased) PDColorSpace.create(cutIccBasedArray, document); // Corrected: Use PDColorSpace.create factory method
        
        float[] inputValue = new float[]{0.4f, 0.5f, 0.6f};
        // Since alternateColorSpace is an sRGB PDICCBased, its toRGB will return the input value directly.
        float[] expectedRGB = inputValue;
        
        // Method calls:
        float[] result = cut.toRGB(inputValue);
        
        // Assertions:
        Assertions.assertArrayEquals(expectedRGB, result, 0.001f);

        document.close();
    }
}