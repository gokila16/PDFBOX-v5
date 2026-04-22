package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDOutlineNode_addFirst_Test {

    private PDOutlineNode outlineNode;
    private PDOutlineItem firstChild;
    private PDOutlineItem secondChild;

    // Concrete subclass of PDOutlineNode for testing
    private static class TestOutlineNode extends PDOutlineNode {
        public TestOutlineNode() {
            super();
        }
        
        // Assuming there is a way to access the children for testing purposes
        public int getNumberOfChildren() {
            return this.getKids().size(); // Assuming getKids() returns a List of children
        }

        public PDOutlineItem getChild(int index) {
            return this.getKids().get(index); // Assuming getKids() returns a List of children
        }
    }

    @BeforeEach
    void setUp() {
        outlineNode = new TestOutlineNode();
        firstChild = new PDOutlineItem(new COSDictionary());
        secondChild = new PDOutlineItem(new COSDictionary());
    }

    @Test
    void testAddFirst_AddsNodeToTopOfChildrenList() {
        // Add the first child
        outlineNode.addFirst(firstChild);
        
        // Verify that the first child is now the first in the list
        assertEquals(1, outlineNode.getNumberOfChildren(), "There should be one child.");
        assertEquals(firstChild, outlineNode.getChild(0), "The first child should be added to the top of the list.");
        
        // Add the second child
        outlineNode.addFirst(secondChild);
        
        // Verify that the second child is now the first in the list
        assertEquals(2, outlineNode.getNumberOfChildren(), "There should be two children now.");
        assertEquals(secondChild, outlineNode.getChild(0), "The second child should be added to the top of the list, pushing the first child down.");
        assertEquals(firstChild, outlineNode.getChild(1), "The first child should now be the second in the list.");
    }

    @Test
    void testAddFirst_ThrowsException_WhenNodeIsPartOfAnotherList() {
        // Add the first child
        outlineNode.addFirst(firstChild);
        
        // Attempt to add the first child again, which should throw an exception
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            outlineNode.addFirst(firstChild);
        });
        
        assertEquals("The given node is part of a list.", exception.getMessage());
    }
}