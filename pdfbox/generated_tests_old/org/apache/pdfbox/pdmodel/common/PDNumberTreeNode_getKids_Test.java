package org.apache.pdfbox.pdmodel.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSInteger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class PDNumberTreeNode_getKids_Test {

    private PDNumberTreeNode parentNode;

    @BeforeEach
    void setUp() {
        // Create a parent node with an empty COSDictionary
        parentNode = new PDNumberTreeNode(new COSDictionary(), PDNumberTreeNode.class);
    }

    @Test
    void testGetKids_NoChildren() {
        // Test when there are no children
        List<PDNumberTreeNode> kids = parentNode.getKids();
        assertTrue(kids.isEmpty(), "Expected empty list when there are no children");
    }

    @Test
    void testGetKids_WithChildren() {
        // Create a COSArray with children
        COSArray kidsArray = new COSArray();
        COSDictionary childDict1 = new COSDictionary();
        COSDictionary childDict2 = new COSDictionary();
        
        // Add some dummy data to the child dictionaries
        childDict1.setItem(COSName.getPDFName("Number"), COSInteger.get(1));
        childDict2.setItem(COSName.getPDFName("Number"), COSInteger.get(2));
        
        kidsArray.add(childDict1);
        kidsArray.add(childDict2);
        
        // Set the kids array to the parent node
        parentNode.setItem(COSName.getPDFName("KIDS"), kidsArray);
        
        // Test when there are children
        List<PDNumberTreeNode> kids = parentNode.getKids();
        assertEquals(2, kids.size(), "Expected 2 children in the list");
        
        // Verify the children are correctly created
        assertEquals(1, kids.get(0).getNumber(), "First child should have number 1");
        assertEquals(2, kids.get(1).getNumber(), "Second child should have number 2");
    }
}