package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDOutlineNode_addLast_Test {

    @Test
    public void addLastThrowsExceptionWhenChildHasPreviousSibling() throws Exception {
        // Setup:
        // The receiver is a PDOutlineNode, instantiated as a PDOutlineItem.
        org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineNode receiver = new org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem();
        org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem newChild = new org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem();
        
        // Create a sibling for newChild using an allowed method (insertSiblingAfter).
        // This makes newChild part of an existing list, ensuring it has a previous sibling.
        // The 'addLast' method's 'requireSingleNode' check should then fail.
        org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem sibling = new org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem();
        sibling.insertSiblingAfter(newChild); 

        // Method calls:
        // Assert that calling addLast with a child that already has a previous sibling throws an IllegalArgumentException.
        Assertions.assertThrows(IllegalArgumentException.class, () -> receiver.addLast(newChild));
        
        // No further assertions are possible due to the strict constraints.
        // Methods like getFirstChild(), getLastChild(), getParent(), getNextSibling(), getPreviousSibling(), and getOpenCount()
        // are not listed in the ALLOWED DEPENDENCY SIGNATURES and thus cannot be called.
    }
}