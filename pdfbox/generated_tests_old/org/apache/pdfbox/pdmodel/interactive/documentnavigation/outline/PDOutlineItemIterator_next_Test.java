package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class PDOutlineItemIterator_next_Test {

    private PDOutlineItemIterator outlineItemIterator;
    private PDOutlineItem firstItem;
    private PDOutlineItem secondItem;
    private PDOutlineItem thirdItem;

    @BeforeEach
    void setUp() {
        // Create a simple outline structure using COSDictionary
        firstItem = new PDOutlineItem(new COSDictionary());
        firstItem.setTitle("First Item");
        
        secondItem = new PDOutlineItem(new COSDictionary());
        secondItem.setTitle("Second Item");
        
        thirdItem = new PDOutlineItem(new COSDictionary());
        thirdItem.setTitle("Third Item");

        // Link the items
        firstItem.setNextSibling(secondItem);
        secondItem.setNextSibling(thirdItem);

        // Initialize the iterator with the first item
        outlineItemIterator = new PDOutlineItemIterator(firstItem);
    }

    @Test
    void testNextReturnsFirstItemOnFirstCall() {
        PDOutlineItem resultItem = outlineItemIterator.next();
        assertEquals("First Item", resultItem.getTitle(), "The first item should be returned on the first call to next()");
    }

    @Test
    void testNextReturnsSecondItemOnSecondCall() {
        outlineItemIterator.next(); // Move to first item
        PDOutlineItem resultItem = outlineItemIterator.next(); // Move to second item
        assertEquals("Second Item", resultItem.getTitle(), "The second item should be returned on the second call to next()");
    }

    @Test
    void testNextReturnsThirdItemOnThirdCall() {
        outlineItemIterator.next(); // Move to first item
        outlineItemIterator.next(); // Move to second item
        PDOutlineItem resultItem = outlineItemIterator.next(); // Move to third item
        assertEquals("Third Item", resultItem.getTitle(), "The third item should be returned on the third call to next()");
    }

    @Test
    void testNextThrowsNoSuchElementExceptionWhenNoMoreItems() {
        outlineItemIterator.next(); // Move to first item
        outlineItemIterator.next(); // Move to second item
        outlineItemIterator.next(); // Move to third item

        // Now there are no more items, so next() should throw an exception
        assertThrows(NoSuchElementException.class, () -> outlineItemIterator.next(), "next() should throw NoSuchElementException when there are no more items");
    }
}