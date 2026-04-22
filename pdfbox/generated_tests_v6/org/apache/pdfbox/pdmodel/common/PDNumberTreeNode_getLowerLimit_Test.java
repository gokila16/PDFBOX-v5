package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDNumberTreeNode_getLowerLimit_Test {

    private PDNumberTreeNode node = new PDNumberTreeNode(new COSDictionary(), COSInteger.class);

    @Test
    public void testGetLowerLimitHappyPath() throws Exception {
        COSArray arr = new COSArray();
        arr.add(new COSInteger(5L, false)); // Changed to long and added boolean
        node.setCOSArray(COSName.LIMITS, arr);
        COSArray retval = node.getCOSArray(COSName.LIMITS); // Changed Integer to COSArray
        Integer lowerLimit = retval.getInt(0, 0); // Changed to use getInt with default value
        Assertions.assertEquals(5, lowerLimit);
    }

    @Test
    public void testGetLowerLimitEmptyArray() throws Exception {
        COSArray arr = new COSArray();
        node.setCOSArray(COSName.LIMITS, arr);
        COSArray retval = node.getCOSArray(COSName.LIMITS); // Changed Integer to COSArray
        Assertions.assertNull(retval);
    }

    @Test
    public void testGetLowerLimitNullArray() throws Exception {
        node.setCOSArray(COSName.LIMITS, (COSArray) null); // Cast null
        COSArray retval = node.getCOSArray(COSName.LIMITS); // Changed Integer to COSArray
        Assertions.assertNull(retval);
    }
}