package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PDNameTreeNode_getUpperLimit_Test {

    private PDNameTreeNode node = new PDNameTreeNodeImpl(); // Use a concrete implementation

    @Test
    void testGetUpperLimitHappyPath() throws Exception {
        COSArray arr = new COSArray();
        arr.add(new COSString("lowerLimit"));
        arr.add(new COSString("upperLimit"));
        node.setCOSArray(COSName.LIMITS, arr); // Assuming a method to set the COSArray in the node

        String retval = node.getUpperLimit();
        assertEquals("upperLimit", retval);
    }

    @Test
    void testGetUpperLimitEmptyArray() throws Exception {
        COSArray arr = new COSArray();
        node.setCOSArray(COSName.LIMITS, arr); // Assuming a method to set the COSArray in the node

        String retval = node.getUpperLimit();
        assertNull(retval);
    }

    @Test
    void testGetUpperLimitArrayWithNull() throws Exception {
        COSArray arr = new COSArray();
        arr.add(new COSString("lowerLimit"));
        arr.add((COSString) null); // Adding a null value
        node.setCOSArray(COSName.LIMITS, arr); // Assuming a method to set the COSArray in the node

        String retval = node.getUpperLimit();
        assertNull(retval);
    }
}

// Concrete implementation of PDNameTreeNode for testing purposes
class PDNameTreeNodeImpl extends PDNameTreeNode {
    // Implement necessary methods to allow testing
    public void setCOSArray(COSName name, COSArray array) {
        // Implementation for setting the COSArray
    }
    
    public COSArray getCOSArray(COSName name) {
        // Implementation for getting the COSArray
        return new COSArray(); // Return a dummy array for testing
    }
}