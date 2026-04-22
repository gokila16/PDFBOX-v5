package org.apache.pdfbox.pdmodel.common.function;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDFunctionType0_getSize_Test {

    @Test
    public void getSizeReturnsCorrectCOSArray() throws IOException, URISyntaxException {
        PDFunctionType0 instance = new PDFunctionType0((COSBase) null);
        COSArray sizes = instance.getSize();
        Assertions.assertNotNull(sizes);
        Assertions.assertTrue(sizes.toCOSNumberIntegerList().size() > 0);
    }

    @Test
    public void getSizeReturnsSameCOSArrayOnSubsequentCalls() throws IOException, URISyntaxException {
        PDFunctionType0 instance = new PDFunctionType0((COSBase) null);
        COSArray firstCall = instance.getSize();
        COSArray secondCall = instance.getSize();
        Assertions.assertSame(firstCall, secondCall);
    }

    @Test
    public void getSizeHandlesNullCOSObject() throws IOException, URISyntaxException {
        PDFunctionType0 instance = new PDFunctionType0((COSBase) null);
        COSArray sizes = instance.getSize();
        Assertions.assertNotNull(sizes);
        Assertions.assertTrue(sizes.toCOSNumberIntegerList().size() >= 0);
    }
}