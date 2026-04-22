package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNull;
import java.lang.Integer;

public class PDNumberTreeNode_getLowerLimit_Test {

    @Test
    public void getLowerLimit_noLimitsArray() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDNumberTreeNode node = new PDNumberTreeNode(dictionary, COSInteger.class);
        // Method calls:
        Integer result = node.getLowerLimit();
        // Assertions:
        assertNull(result);
    }

    @Test
    public void getLowerLimit_limitsArrayWithNullFirstElement() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray limitsArray = new COSArray();
        COSNull cosNull = COSNull.NULL;
        limitsArray.add(cosNull);
        dictionary.setItem(COSName.LIMITS, limitsArray);
        PDNumberTreeNode node = new PDNumberTreeNode(dictionary, COSInteger.class);
        // Method calls:
        Integer result = node.getLowerLimit();
        // Assertions:
        assertEquals(Integer.valueOf(-1), result);
    }

    @Test
    public void getLowerLimit_limitsArrayWithIntegerFirstElement() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray limitsArray = new COSArray();
        COSInteger lowerLimitValue = COSInteger.get(100);
        limitsArray.add(lowerLimitValue);
        dictionary.setItem(COSName.LIMITS, limitsArray);
        PDNumberTreeNode node = new PDNumberTreeNode(dictionary, COSInteger.class);
        // Method calls:
        Integer result = node.getLowerLimit();
        // Assertions:
        assertNotNull(result);
        assertEquals(Integer.valueOf(100), result);
    }
}