package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PDOutlineItemIterator_hasNext_Test {

    private PDOutlineItem startingItem;
    private PDOutlineItem currentItem;
    private PDOutlineItem siblingItem;
    private PDOutlineItemIterator outlineItemIterator;

    @BeforeEach
    void setUp() {
        startingItem = new PDOutlineItem();
        currentItem = new PDOutlineItem();
        siblingItem = new PDOutlineItem();

        // Set up the outline structure
        startingItem.setNextSibling(currentItem);
        currentItem.setNextSibling(siblingItem);
    }

    @Test
    void testHasNext_WhenCurrentItemIsNull_ShouldReturnTrue() {
        outlineItemIterator = new PDOutlineItemIterator(startingItem);
        // Directly test hasNext without setting current item
        assertTrue(outlineItemIterator.hasNext(), "Expected hasNext() to return true when currentItem is null.");
    }

    @Test
    void testHasNext_WhenStartingItemIsNull_ShouldReturnFalse() {
        outlineItemIterator = new PDOutlineItemIterator(null);
        assertFalse(outlineItemIterator.hasNext(), "Expected hasNext() to return false when startingItem is null.");
    }

    @Test
    void testHasNext_WhenCurrentItemHasNextSibling_ShouldReturnTrue() {
        outlineItemIterator = new PDOutlineItemIterator(startingItem);
        // Simulate the iterator being at the currentItem
        outlineItemIterator = new PDOutlineItemIterator(currentItem);
        assertTrue(outlineItemIterator.hasNext(), "Expected hasNext() to return true when currentItem has a next sibling.");
    }

    @Test
    void testHasNext_WhenCurrentItemIsLastSibling_ShouldReturnFalse() {
        outlineItemIterator = new PDOutlineItemIterator(currentItem);
        // Simulate the iterator being at the last sibling
        outlineItemIterator = new PDOutlineItemIterator(siblingItem);
        assertFalse(outlineItemIterator.hasNext(), "Expected hasNext() to return false when currentItem is the last sibling.");
    }

    @Test
    void testHasNext_WhenCurrentItemIsStartingItem_ShouldReturnFalse() {
        outlineItemIterator = new PDOutlineItemIterator(startingItem);
        // Simulate the iterator being at the startingItem
        outlineItemIterator = new PDOutlineItemIterator(startingItem);
        assertFalse(outlineItemIterator.hasNext(), "Expected hasNext() to return false when currentItem is the startingItem.");
    }
}