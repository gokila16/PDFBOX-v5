package org.apache.pdfbox.pdmodel.common;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PDNumberTreeNode_getKids_Test {

    @Test
    public void getKidsReturnsNullWhenNoKidsEntry() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDNumberTreeNode node = new PDNumberTreeNode(dictionary, PDNumberTreeNode.class); // Assuming constructor PDNumberTreeNode(COSDictionary, Class)

        // Method calls:
        List<PDNumberTreeNode> result = node.getKids();

        // Assertions:
        assertNull(result);
    }

    @Test
    public void getKidsReturnsEmptyListWhenEmptyKidsArray() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray kidsArray = new COSArray();
        dictionary.setItem(COSName.KIDS, kidsArray);
        PDNumberTreeNode node = new PDNumberTreeNode(dictionary, PDNumberTreeNode.class); // Assuming constructor PDNumberTreeNode(COSDictionary, Class)

        // Method calls:
        List<PDNumberTreeNode> result = node.getKids();

        // Assertions:
        assertNotNull(result);
        assertTrue(result.isEmpty());
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.common.COSArrayList);
    }

    @Test
    public void getKidsReturnsListWithOneChild() throws Exception {
        // Setup:
        COSDictionary childDict = new COSDictionary();
        COSArray kidsArray = new COSArray();
        kidsArray.add(childDict);
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.KIDS, kidsArray);
        PDNumberTreeNode node = new PDNumberTreeNode(dictionary, PDNumberTreeNode.class); // Assuming constructor PDNumberTreeNode(COSDictionary, Class)

        // Method calls:
        List<PDNumberTreeNode> result = node.getKids();

        // Assertions:
        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.common.COSArrayList);
        assertTrue(result.get(0) instanceof PDNumberTreeNode);
    }

    @Test
    public void getKidsReturnsListWithMultipleChildren() throws Exception {
        // Setup:
        COSDictionary childDict1 = new COSDictionary();
        COSDictionary childDict2 = new COSDictionary();
        COSArray kidsArray = new COSArray();
        kidsArray.add(childDict1);
        kidsArray.add(childDict2);
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.KIDS, kidsArray);
        PDNumberTreeNode node = new PDNumberTreeNode(dictionary, PDNumberTreeNode.class); // Assuming constructor PDNumberTreeNode(COSDictionary, Class)

        // Method calls:
        List<PDNumberTreeNode> result = node.getKids();

        // Assertions:
        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result instanceof org.apache.pdfbox.pdmodel.common.COSArrayList);
        assertTrue(result.get(0) instanceof PDNumberTreeNode);
        assertTrue(result.get(1) instanceof PDNumberTreeNode);
    }
}