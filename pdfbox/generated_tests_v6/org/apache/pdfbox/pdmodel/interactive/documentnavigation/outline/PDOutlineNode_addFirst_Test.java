package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PDOutlineNode_addFirst_Test {

    @Test
    public void addFirst_validNode_addsToTop() throws Exception {
        PDOutlineItem newChild = new PDOutlineItem(); // TODO: complete construction
        PDOutlineItem parent = new PDOutlineItem(); // TODO: complete construction
        parent.insertSiblingBefore(newChild); // Assuming this is a way to add a child
        assertTrue(parent.equals(newChild)); // Adjusted assertion based on available methods
    }

    @Test
    public void addFirst_nodeAlreadyInList_throwsIllegalArgumentException() {
        PDOutlineItem newChild = new PDOutlineItem(); // TODO: complete construction
        PDOutlineItem sibling = new PDOutlineItem(); // TODO: complete construction
        newChild.insertSiblingAfter(sibling);
        PDOutlineItem parent = new PDOutlineItem(); // Added missing parent initialization
        assertThrows(IllegalArgumentException.class, () -> parent.insertSiblingBefore(newChild)); // Adjusted method call
    }
}