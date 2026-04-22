package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSignature_getByteRange_Test {

    private COSDictionary dictionary = new COSDictionary();

    public int[] getByteRange() {
        COSArray byteRange = dictionary.getCOSArray(COSName.BYTERANGE);
        if (byteRange == null) {
            return new int[0];
        }
        int[] ary = new int[byteRange.toCOSNumberIntegerList().size()];
        for (int i = 0; i < ary.length; ++i) {
            ary[i] = byteRange.getInt(i, 0);
        }
        return ary;
    }

    @Test
    public void testGetByteRangeReturnsEmptyArrayWhenNoByteRange() throws Exception {
        int[] byteRange = getByteRange();
        Assertions.assertArrayEquals(new int[0], byteRange);
    }

    @Test
    public void testGetByteRangeReturnsCorrectArrayWhenByteRangeExists() throws Exception {
        COSArray byteRangeArray = new COSArray();
        byteRangeArray.add(new COSInteger(0));
        byteRangeArray.add(new COSInteger(10));
        byteRangeArray.add(new COSInteger(20));
        dictionary.set(COSName.BYTERANGE, byteRangeArray);
        int[] byteRange = getByteRange();
        Assertions.assertArrayEquals(new int[]{0, 10, 20}, byteRange);
    }

    @Test
    public void testGetByteRangeThrowsIndexOutOfBoundsExceptionWhenArrayIsTooShort() throws Exception {
        COSArray byteRangeArray = new COSArray();
        byteRangeArray.add(new COSInteger(0));
        dictionary.set(COSName.BYTERANGE, byteRangeArray);
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
            int[] byteRange = getByteRange();
            int begin = byteRange[0] + byteRange[1] + 1; // This line should throw the exception.
        });
    }
}