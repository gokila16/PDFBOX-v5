package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRange;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class FDFIconFit_getFractionalSpaceToAllocate_Test {

    @Test
    void happyPathTest() throws Exception {
        FDFIconFit instance = new FDFIconFit();
        COSArray array = instance.getCOSArray(COSName.A); 
        PDRange retval = instance.getFractionalSpaceToAllocate();
        assertEquals(0.5f, retval.getMin());
        assertEquals(0.5f, retval.getMax());
    }

    @Test
    void arrayProvidedTest() throws Exception {
        FDFIconFit instance = new FDFIconFit();
        COSArray array = new COSArray();
        array.setFloatArray(new float[]{0.3f, 0.7f});
        instance.set(COSName.A, array);
        PDRange retval = instance.getFractionalSpaceToAllocate();
        assertEquals(0.3f, retval.getMin());
        assertEquals(0.7f, retval.getMax());
    }

    @Test
    void nullArrayTest() throws Exception {
        FDFIconFit instance = new FDFIconFit();
        PDRange retval = instance.getFractionalSpaceToAllocate();
        assertNotNull(retval);
        assertEquals(0.5f, retval.getMin());
        assertEquals(0.5f, retval.getMax());
    }
}