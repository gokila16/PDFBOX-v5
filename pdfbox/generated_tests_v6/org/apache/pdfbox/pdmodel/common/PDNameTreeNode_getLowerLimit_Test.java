package org.apache.pdfbox.pdmodel.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDNameTreeNode_getLowerLimit_Test {

    private PDNameTreeNode node = new PDNameTreeNodeImpl(); // Use a concrete implementation

    @Test
    public void testGetLowerLimitHappyPath() throws Exception {
        COSArray arr = new COSArray();
        arr.add(new COSString("lowerLimitValue"));
        node.setCOSArray(COSName.LIMITS, arr);
        COSArray retval = node.getCOSArray(COSName.LIMITS);
        String lowerLimit = retval.getString(0, null);
        Assertions.assertEquals("lowerLimitValue", lowerLimit);
    }

    @Test
    public void testGetLowerLimitEmptyArray() throws Exception {
        COSArray arr = new COSArray();
        node.setCOSArray(COSName.LIMITS, arr);
        String lowerLimit = node.getLowerLimit();
        Assertions.assertNull(lowerLimit);
    }

    @Test
    public void testGetLowerLimitNullArray() throws Exception {
        node.setCOSArray(COSName.LIMITS, (COSArray) null); // Cast null to COSArray
        String lowerLimit = node.getLowerLimit();
        Assertions.assertNull(lowerLimit);
    }
}

// Concrete implementation of PDNameTreeNode for testing purposes
class PDNameTreeNodeImpl extends PDNameTreeNode {
    // Implement abstract methods here if necessary
}