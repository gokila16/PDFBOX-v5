package org.apache.pdfbox.pdmodel.common.function;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.pdmodel.common.PDRange;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFunctionType0_getDecodeForParameter_Test {

    @Test
    public void getDecodeForParameter_happyPath() throws IOException {
        PDFunctionType0 instance = new PDFunctionType0((COSBase) null);
        COSArray decodeValues = new COSArray();
        decodeValues.add(new COSInteger(0L)); // min value
        decodeValues.add(new COSInteger(10L)); // max value
        instance.setDecodeValues(decodeValues); // Assuming a setter exists for the purpose of this test
        PDRange retval = instance.getDecodeForParameter(0);
        Assertions.assertNotNull(retval);
        Assertions.assertEquals(0, retval.getMin());
        Assertions.assertEquals(10, retval.getMax());
    }

    @Test
    public void getDecodeForParameter_edgeCase() throws IOException {
        PDFunctionType0 instance = new PDFunctionType0((COSBase) null);
        PDRange retval = instance.getDecodeForParameter(0);
        Assertions.assertNull(retval);
    }

    @Test
    public void getDecodeForParameter_invalidParamNum() throws IOException {
        PDFunctionType0 instance = new PDFunctionType0((COSBase) null);
        COSArray decodeValues = new COSArray();
        decodeValues.add(new COSInteger(0L)); // min value
        decodeValues.add(new COSInteger(10L)); // max value
        instance.setDecodeValues(decodeValues); // Assuming a setter exists for the purpose of this test
        PDRange retval = instance.getDecodeForParameter(1); // paramNum is out of bounds
        Assertions.assertNull(retval);
    }
}