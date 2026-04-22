package org.apache.pdfbox.pdmodel.common.function;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.pdmodel.common.PDRange;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFunctionType0_getEncodeForParameter_Test {

    @Test
    public void getEncodeForParameter_validParamNum_returnsPDRange() throws Exception {
        PDFunctionType0 instance = new PDFunctionType0((COSBase) null);
        COSArray encodeValues = new COSArray();
        encodeValues.add(new COSInteger(0L));
        encodeValues.add(new COSInteger(10L));
        instance.setEncodeValues(encodeValues); // Assuming a setter exists for testing
        int paramNum = 0;
        PDRange retval = instance.getEncodeForParameter(paramNum);
        Assertions.assertNotNull(retval);
        Assertions.assertEquals(0, retval.getMin());
        Assertions.assertEquals(10, retval.getMax());
    }

    @Test
    public void getEncodeForParameter_paramNumOutOfBounds_returnsNull() throws Exception {
        PDFunctionType0 instance = new PDFunctionType0((COSBase) null);
        COSArray encodeValues = new COSArray();
        encodeValues.add(new COSInteger(0L));
        encodeValues.add(new COSInteger(10L));
        instance.setEncodeValues(encodeValues); // Assuming a setter exists for testing
        int paramNum = 2; // Out of bounds
        PDRange retval = instance.getEncodeForParameter(paramNum);
        Assertions.assertNull(retval);
    }

    @Test
    public void getEncodeForParameter_nullEncodeValues_returnsNull() throws Exception {
        PDFunctionType0 instance = new PDFunctionType0((COSBase) null);
        int paramNum = 0;
        PDRange retval = instance.getEncodeForParameter(paramNum);
        Assertions.assertNull(retval);
    }
}