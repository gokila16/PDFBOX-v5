package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

// Concrete subclass for testing purposes
class TestPDNameTreeNode extends PDNameTreeNode<TestPDNameTreeNode> {
    public TestPDNameTreeNode() {
        super();
    }

    @Override
    protected TestPDNameTreeNode createChildNode(COSDictionary dictionary) {
        return new TestPDNameTreeNode(); // Simple implementation for testing
    }
}

public class PDNameTreeNode_setKids_Test {

    private TestPDNameTreeNode parentNode;
    private TestPDNameTreeNode childNode1;
    private TestPDNameTreeNode childNode2;

    @BeforeEach
    void setUp() {
        parentNode = new TestPDNameTreeNode();
        childNode1 = new TestPDNameTreeNode();
        childNode2 = new TestPDNameTreeNode();
    }

    @Test
    void testSetKids_withNonEmptyList_setsKidsAndParent() {
        List<TestPDNameTreeNode> kidsList = new ArrayList<>();
        kidsList.add(childNode1);
        kidsList.add(childNode2);

        parentNode.setKids(kidsList);

        // Verify that the kids are set correctly
        assertEquals(new COSArray(kidsList), parentNode.getKids());
        // Verify that the parent of the kids is set to the parentNode
        assertEquals(parentNode, childNode1.getParent());
        assertEquals(parentNode, childNode2.getParent());
        // Verify that the NAMES item is null for root nodes
        assertNull(parentNode.getNames());
    }

    @Test
    void testSetKids_withEmptyList_removesKids() {
        List<TestPDNameTreeNode> emptyKidsList = new ArrayList<>();

        parentNode.setKids(emptyKidsList);

        // Verify that the kids are removed
        assertNull(parentNode.getKids());
        // Verify that the LIMITS item is also removed
        assertNull(parentNode.getLimits());
    }

    @Test
    void testSetKids_withNullList_removesKids() {
        parentNode.setKids(null);

        // Verify that the kids are removed
        assertNull(parentNode.getKids());
        // Verify that the LIMITS item is also removed
        assertNull(parentNode.getLimits());
    }
}