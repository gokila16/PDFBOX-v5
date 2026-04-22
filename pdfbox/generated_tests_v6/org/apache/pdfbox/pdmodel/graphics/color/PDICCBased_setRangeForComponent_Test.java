package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.PDRange;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDICCBased_setRangeForComponent_Test {

    private COSStream stream = new COSStream();

    public void setRangeForComponent(PDRange range, int n) {
        COSArray rangeArray = stream.getCOSObject().getCOSArray(COSName.RANGE);
        if (rangeArray == null) {
            rangeArray = new COSArray();
            stream.getCOSObject().setItem(COSName.RANGE, rangeArray);
        }
        // extend range array with default values if needed
        while (rangeArray.toFloatArray().length < (n + 1) * 2) {
            rangeArray.add(COSFloat.ZERO);
            rangeArray.add(COSFloat.ONE);
        }
        rangeArray.set(n * 2, new COSFloat(range.getMin()));
        rangeArray.set(n * 2 + 1, new COSFloat(range.getMax()));
    }

    @Test
    public void setRangeForComponent_happyPath() throws Exception {
        PDRange range = new PDRange(0.0, 1.0);
        COSArray rangeArray = stream.getCOSObject().getCOSArray(COSName.RANGE);
        if (rangeArray == null) {
            rangeArray = new COSArray();
            stream.getCOSObject().setItem(COSName.RANGE, rangeArray);
        }
        rangeArray.add(COSFloat.ZERO);
        rangeArray.add(COSFloat.ONE);
        rangeArray.set(0, new COSFloat(0.0f));
        rangeArray.set(1, new COSFloat(1.0f));
        setRangeForComponent(range, 0);
        Assertions.assertEquals(0.0f, rangeArray.getObject(0).floatValue());
        Assertions.assertEquals(1.0f, rangeArray.getObject(1).floatValue());
    }

    @Test
    public void setRangeForComponent_edgeCase() throws Exception {
        PDRange range = new PDRange(0.0, 1.0);
        COSArray rangeArray = stream.getCOSObject().getCOSArray(COSName.RANGE);
        if (rangeArray == null) {
            rangeArray = new COSArray();
            stream.getCOSObject().setItem(COSName.RANGE, rangeArray);
        }
        rangeArray.add(COSFloat.ZERO);
        rangeArray.add(COSFloat.ONE);
        setRangeForComponent(range, 2);
        Assertions.assertEquals(0.0f, rangeArray.getObject(4).floatValue());
        Assertions.assertEquals(1.0f, rangeArray.getObject(5).floatValue());
        Assertions.assertEquals(0.0f, rangeArray.getObject(2).floatValue());
        Assertions.assertEquals(1.0f, rangeArray.getObject(3).floatValue());
    }

    @Test
    public void setRangeForComponent_nullRange() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> setRangeForComponent(null, 0));
    }
}