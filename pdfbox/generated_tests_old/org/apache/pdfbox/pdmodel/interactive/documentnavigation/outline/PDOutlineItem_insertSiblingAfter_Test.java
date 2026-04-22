package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDOutlineItem_insertSiblingAfter_Test {

    private PDOutlineItem currentItem;
    private PDOutlineItem newSibling;
    private PDOutlineItem nextSibling;
    private PDOutlineNode parentNode;

    @BeforeEach
    void setUp() {
        // Initialize the current item, new sibling, and next sibling
        currentItem = new PDOutlineItem();
        newSibling = new PDOutlineItem();
        nextSibling = new PDOutlineItem();
        
        // Set up a parent node and link the current item to it
        parentNode = new PDOutlineNode();
        currentItem.setParent(parentNode);
        currentItem.setNextSibling(nextSibling);
        nextSibling.setPreviousSibling(currentItem);
        parentNode.setLastChild(nextSibling);
    }

    @Test
    void testInsertSiblingAfter_WithValidSibling() {
        // Act: Insert the new sibling after the current item
        currentItem.insertSiblingAfter(newSibling);

        // Assert: Verify the new sibling is correctly linked
        assertEquals(newSibling.getPreviousSibling(), currentItem, "The new sibling's previous sibling should be the current item.");
        assertEquals(currentItem.getNextSibling(), newSibling, "The current item's next sibling should be the new sibling.");
        assertEquals(newSibling.getNextSibling(), nextSibling, "The new sibling's next sibling should be the original next sibling.");
        assertEquals(nextSibling.getPreviousSibling(), newSibling, "The original next sibling's previous sibling should be the new sibling.");
        assertEquals(parentNode.getLastChild(), nextSibling, "The parent's last child should remain the same.");
    }

    @Test
    void testInsertSiblingAfter_WithExistingSibling_ThrowsException() {
        // Arrange: Set a previous sibling for the new sibling
        PDOutlineItem existingSibling = new PDOutlineItem();
        newSibling.setPreviousSibling(existingSibling);

        // Act & Assert: Verify that an exception is thrown when trying to insert a sibling that already has a sibling
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            currentItem.insertSiblingAfter(newSibling);
        });
        assertEquals("Sibling node is part of a list", exception.getMessage());
    }
}