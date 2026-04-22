package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;

public class PDNameTreeNode_getLowerLimit_Test {

    @Test
    void getLowerLimitReturnsNullWhenLimitsEntryIsMissing() throws Exception {
        // Setup:
        COSDictionary node = new COSDictionary();
        PDNameTreeNode<Object> nameTreeNode = new PDNameTreeNode<>(node);

        // Method calls:
        String result = nameTreeNode.getLowerLimit();

        // Assertions:
        assertNull(result);
    }

    @Test
    void getLowerLimitReturnsCorrectStringWhenLimitsEntryExistsWithCOSString() throws Exception {
        // Setup:
        COSDictionary node = new COSDictionary();
        COSArray limitsArray = new COSArray();
        COSString cosString = new COSString("TestLowerLimit");
        limitsArray.add((COSBase) cosString);
        node.setItem(COSName.LIMITS, (COSBase) limitsArray);
        PDNameTreeNode<Object> nameTreeNode = new PDNameTreeNode<>(node);

        // Method calls:
        String result = nameTreeNode.getLowerLimit();

        // Assertions:
        assertEquals("TestLowerLimit", result);
    }

    @Test
    void getLowerLimitReturnsNullWhenLimitsEntryExistsButArrayIsEmpty() throws Exception {
        // Setup:
        COSDictionary node = new COSDictionary();
        COSArray limitsArray = new COSArray();
        node.setItem(COSName.LIMITS, (COSBase) limitsArray);
        PDNameTreeNode<Object> nameTreeNode = new PDNameTreeNode<>(node);

        // Method calls:
        String result = nameTreeNode.getLowerLimit();

        // Assertions:
        assertNull(result);
    }

    @Test
    void getLowerLimitReturnsNullWhenLimitsEntryExistsButArrayContainsNullAtIndexZero() throws Exception {
        // Setup:
        COSDictionary node = new COSDictionary();
        COSArray limitsArray = new COSArray();
        limitsArray.add((COSBase) null);
        node.setItem(COSName.LIMITS, (COSBase) limitsArray);
        PDNameTreeNode<Object> nameTreeNode = new PDNameTreeNode<>(node);

        // Method calls:
        String result = nameTreeNode.getLowerLimit();

        // Assertions:
        assertNull(result);
    }
}