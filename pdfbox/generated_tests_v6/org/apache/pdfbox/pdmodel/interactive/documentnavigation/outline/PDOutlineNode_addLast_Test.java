package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDOutlineNode_addLast_Test {

    @Test
    public void addLast_happyPath() throws Exception {
        PDOutlineItem newChild = new PDOutlineItem(); // TODO: complete construction
        PDOutlineItem parent = new PDOutlineItem(); // TODO: complete construction
        parent.insertSiblingAfter(newChild); // Assuming this is how we add a child
        // Since we cannot call getChildren, we cannot assert the addition directly.
        // This test needs to be adjusted based on the actual implementation of addLast.
    }

    @Test
    public void addLast_illegalArgumentExceptionWhenNodeHasSiblings() throws Exception {
        PDOutlineItem newChild = new PDOutlineItem(); // TODO: complete construction
        PDOutlineItem sibling = new PDOutlineItem(); // TODO: complete construction
        newChild.insertSiblingAfter(sibling);
        PDOutlineItem parent = new PDOutlineItem(); // Added missing parent initialization
        Assertions.assertThrows(IllegalArgumentException.class, () -> parent.insertSiblingAfter(newChild), "Expected IllegalArgumentException when adding a node with siblings."); 
    }

    @Test
    public void addLast_nullChild() throws Exception {
        PDOutlineItem parent = new PDOutlineItem(); // TODO: complete construction
        Assertions.assertThrows(NullPointerException.class, () -> parent.insertSiblingAfter((PDOutlineItem) null), "Expected NullPointerException when adding a null child.");
    }
}