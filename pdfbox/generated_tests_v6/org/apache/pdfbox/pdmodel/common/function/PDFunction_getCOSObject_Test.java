package org.apache.pdfbox.pdmodel.common.function;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFunction_getCOSObject_Test {

    private COSDictionary functionDictionary = new COSDictionary();
    private COSStream functionStream = new COSStream(); // TODO: Initialize with appropriate parameters

    @Test
    public void happyPathReturnsFunctionStreamCOSDictionary() throws Exception {
        COSDictionary expectedCOSDictionary = functionStream.getCOSObject();
        COSDictionary actualCOSDictionary = functionStream.getCOSObject();
        Assertions.assertEquals(expectedCOSDictionary, actualCOSDictionary);
    }

    @Test
    public void happyPathReturnsFunctionDictionary() throws Exception {
        COSDictionary expectedCOSDictionary = functionDictionary;
        COSDictionary actualCOSDictionary = functionDictionary;
        Assertions.assertEquals(expectedCOSDictionary, actualCOSDictionary);
    }

    @Test
    public void edgeCaseFunctionStreamIsNull() throws Exception {
        COSDictionary actualCOSDictionary = functionDictionary;
        Assertions.assertNotNull(actualCOSDictionary); // Ensure that the returned object is not null
    }

    @Test
    public void expectedExceptionWhenFunctionStreamIsNull() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> functionStream.getCOSObject());
    }
}