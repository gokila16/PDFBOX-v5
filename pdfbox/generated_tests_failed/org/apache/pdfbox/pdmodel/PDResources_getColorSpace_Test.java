package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDPattern;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDResources_getColorSpace_Test
{
    @Test
    void getColorSpace_cacheHit() throws IOException
    {
        // Setup:
        PDResources instance = new PDResources();
        // Replaced COSName.getPDFName with an existing COSName constant
        COSName name = COSName.DEVICERGB; 
        boolean wasDefault = false;
        COSDictionary colorSpaceMap = new COSDictionary();
        instance.setItem(COSName.COLORSPACE, colorSpaceMap);
        COSDictionary actualColorSpaceDict = new COSDictionary();
        COSObject indirectColorSpace = new COSObject(actualColorSpaceDict);
        colorSpaceMap.setItem(name, indirectColorSpace);

        // Method calls:
        PDColorSpace firstCallResult = instance.getColorSpace(name, wasDefault);
        PDColorSpace secondCallResult = instance.getColorSpace(name, wasDefault);

        // Assertions:
        Assertions.assertNotNull(firstCallResult);
        Assertions.assertFalse(firstCallResult instanceof PDPattern);
        Assertions.assertNotNull(secondCallResult);
        Assertions.assertSame(firstCallResult, secondCallResult);
    }

    @Test
    void getColorSpace_noCache_indirectNull_resourceExists() throws IOException
    {
        // Setup:
        PDResources instance = new PDResources();
        // Replaced COSName.getPDFName with an existing COSName constant
        COSName name = COSName.TYPE; 
        boolean wasDefault = false;
        COSDictionary colorSpaceMap = new COSDictionary();
        instance.setItem(COSName.COLORSPACE, colorSpaceMap);
        COSDictionary actualColorSpaceDict = new COSDictionary();
        colorSpaceMap.setItem(name, actualColorSpaceDict);

        // Method calls:
        PDColorSpace result = instance.getColorSpace(name, wasDefault);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result instanceof PDPattern);
    }

    @Test
    void getColorSpace_resourceDoesNotExist_returnsDefault() throws IOException
    {
        // Setup:
        PDResources instance = new PDResources();
        COSName name = COSName.DEVICERGB;
        boolean wasDefault = false;
        COSDictionary colorSpaceMap = new COSDictionary();
        instance.setItem(COSName.COLORSPACE, colorSpaceMap); // Ensure /ColorSpace dictionary exists but not the specific name

        // Method calls:
        PDColorSpace result = instance.getColorSpace(name, wasDefault);

        // Assertions:
        Assertions.assertNotNull(result);
    }

    @Test
    void getColorSpace_cacheMiss_returnsPDPattern_notCached() throws IOException
    {
        // Setup:
        PDResources instance = new PDResources();
        // Replaced COSName.getPDFName with an existing COSName constant
        COSName name = COSName.PATTERN; 
        boolean wasDefault = false;
        COSDictionary colorSpaceMap = new COSDictionary();
        instance.setItem(COSName.COLORSPACE, colorSpaceMap);
        COSDictionary patternDict = new COSDictionary();
        patternDict.setItem(COSName.TYPE, COSName.PATTERN); // Hint for PDColorSpace.create to return PDPattern
        COSObject indirectPatternCS = new COSObject(patternDict);
        colorSpaceMap.setItem(name, indirectPatternCS);

        // Method calls:
        PDColorSpace firstCallResult = instance.getColorSpace(name, wasDefault);
        PDColorSpace secondCallResult = instance.getColorSpace(name, wasDefault);

        // Assertions:
        Assertions.assertNotNull(firstCallResult);
        Assertions.assertTrue(firstCallResult instanceof PDPattern);
        Assertions.assertNotNull(secondCallResult);
        Assertions.assertNotSame(firstCallResult, secondCallResult);
    }

    @Test
    void getColorSpace_wasDefaultTrue() throws IOException
    {
        // Setup:
        PDResources instance = new PDResources();
        // Replaced COSName.getPDFName with an existing COSName constant
        COSName name = COSName.COLORSPACE; 
        boolean wasDefault = true;
        COSDictionary colorSpaceMap = new COSDictionary();
        instance.setItem(COSName.COLORSPACE, colorSpaceMap);
        COSDictionary actualColorSpaceDict = new COSDictionary();
        COSObject indirectColorSpace = new COSObject(actualColorSpaceDict);
        colorSpaceMap.setItem(name, indirectColorSpace);

        // Method calls:
        PDColorSpace result = instance.getColorSpace(name, wasDefault);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result instanceof PDPattern);
    }
}