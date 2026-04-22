package org.apache.pdfbox.pdmodel.common.function;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFunctionType3_getEncode_Test {

    @Test
    public void happyPathGetEncode() throws Exception {
        PDFunctionType3 instance = new PDFunctionType3((COSBase) null);
        COSArray encodeValues = instance.getEncode();
        Assertions.assertNotNull(encodeValues);
    }

    @Test
    public void edgeCaseGetEncodeWhenEncodeIsNull() throws Exception {
        PDFunctionType3 instance = new PDFunctionType3((COSBase) null);
        COSArray encodeValues = instance.getEncode();
        Assertions.assertNotNull(encodeValues);
    }

    @Test
    public void expectedExceptionGetEncodeWhenNull() throws Exception {
        PDFunctionType3 instance = new PDFunctionType3((COSBase) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getEncode());
    }
}