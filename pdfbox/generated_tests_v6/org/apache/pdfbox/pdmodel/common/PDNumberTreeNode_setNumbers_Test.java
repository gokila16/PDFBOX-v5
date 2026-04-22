package org.apache.pdfbox.pdmodel.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNull;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDNumberTreeNode_setNumbers_Test {

    private PDNumberTreeNode node = new PDNumberTreeNode(new COSDictionary(), COSObjectable.class);

    @Test
    public void setNumbers_withValidMap_shouldSetNumbersAndLimits() throws Exception {
        Map<Integer, COSObjectable> numbers = new HashMap<>();
        numbers.put(1, new COSObjectableImpl());
        numbers.put(2, new COSObjectableImpl());

        node.setNumbers(numbers);

        COSArray expectedArray = new COSArray();
        expectedArray.add(COSInteger.get(1));
        expectedArray.add(new COSObjectableImpl());
        expectedArray.add(COSInteger.get(2));
        expectedArray.add(new COSObjectableImpl());

        Assertions.assertEquals(expectedArray, node.getItem(COSName.NUMS));
        Assertions.assertEquals(1, node.getLowerLimit());
        Assertions.assertEquals(2, node.getUpperLimit());
    }

    @Test
    public void setNumbers_withNullMap_shouldClearNumbersAndLimits() throws Exception {
        Map<Integer, COSObjectable> numbers = null;

        node.setNumbers(numbers);

        Assertions.assertNull(node.getItem(COSName.NUMS));
        Assertions.assertNull(node.getItem(COSName.LIMITS));
    }

    @Test
    public void setNumbers_withEmptyMap_shouldSetLimitsToNull() throws Exception {
        Map<Integer, COSObjectable> numbers = new HashMap<>();

        node.setNumbers(numbers);

        Assertions.assertNotNull(node.getItem(COSName.NUMS));
        Assertions.assertTrue(node.getItem(COSName.NUMS) instanceof COSArray);
        Assertions.assertNull(node.getLowerLimit());
        Assertions.assertNull(node.getUpperLimit());
    }
}