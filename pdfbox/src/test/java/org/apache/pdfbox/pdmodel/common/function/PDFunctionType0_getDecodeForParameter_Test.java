package org.apache.pdfbox.pdmodel.common.function;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary; // Added import for COSDictionary
import org.apache.pdfbox.pdmodel.common.PDRange;
import org.apache.pdfbox.pdmodel.common.function.PDFunctionType0;

public class PDFunctionType0_getDecodeForParameter_Test {

    @Test
    void getDecodeForParameterReturnsNullWhenDecodeValuesAreNull() throws Exception {
        // Setup
        // The original test passed (COSBase)null to the constructor, which caused PDFunctionType0.getCOSObject()
        // to return null. This led to a NullPointerException when getDecodeValues() tried to call
        // getCOSObject().getCOSArray(COSName.DECODE).
        // To fix this, we need to provide a non-null COSDictionary to the constructor.
        // An empty COSDictionary will ensure that getCOSObject() returns a valid dictionary,
        // but getCOSArray(COSName.DECODE) will return null (as the DECODE entry is not present),
        // thus making getDecodeValues() return null as intended by the test.
        PDFunctionType0 instance = new PDFunctionType0(new COSDictionary());
        int paramNum = 0;

        // Method calls
        PDRange result = instance.getDecodeForParameter(paramNum);

        // Assertions
        Assertions.assertNull(result);
    }
}