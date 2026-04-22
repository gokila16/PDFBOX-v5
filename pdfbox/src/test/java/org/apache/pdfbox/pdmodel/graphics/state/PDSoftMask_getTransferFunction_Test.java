package org.apache.pdfbox.pdmodel.graphics.state;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Assertions.assertSame;
import org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class PDSoftMask_getTransferFunction_Test
{
    @Test
    void getTransferFunction_firstCall_functionExists() throws IOException
    {
        // Setup:
        COSDictionary functionCosDict = new COSDictionary();
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.TR, functionCosDict);
        PDSoftMask instance = new PDSoftMask(cosDictionary);

        // Method calls:
        PDFunction result = instance.getTransferFunction();

        // Assertions:
        assertNotNull(result);
        COSDictionary actualCosObject = result.getCOSObject();
        assertSame(functionCosDict, actualCosObject);
    }

    @Test
    void getTransferFunction_subsequentCall_returnsCachedFunction() throws IOException
    {
        // Setup:
        COSDictionary functionCosDict = new COSDictionary();
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.TR, functionCosDict);
        PDSoftMask instance = new PDSoftMask(cosDictionary);
        PDFunction firstResult = instance.getTransferFunction();

        // Method calls:
        PDFunction secondResult = instance.getTransferFunction();

        // Assertions:
        assertNotNull(secondResult);
        assertSame(firstResult, secondResult);
    }

    @Test
    void getTransferFunction_firstCall_noTransferFunctionEntry() throws IOException
    {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        PDSoftMask instance = new PDSoftMask(cosDictionary);

        // Method calls:
        PDFunction result = instance.getTransferFunction();

        // Assertions:
        assertNull(result);
        PDFunction secondResult = instance.getTransferFunction();
        assertNull(secondResult);
    }

    @Test
    void getTransferFunction_firstCall_creationThrowsIOException() throws Exception
    {
        // Setup:
        COSArray malformedCosArray = new COSArray();
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.TR, malformedCosArray);
        PDSoftMask instance = new PDSoftMask(cosDictionary);

        // Method calls & Assertions:
        assertThrows(IOException.class, () -> instance.getTransferFunction());
    }
}