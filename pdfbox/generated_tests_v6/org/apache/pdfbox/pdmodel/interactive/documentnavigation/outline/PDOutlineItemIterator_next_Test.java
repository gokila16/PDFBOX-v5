package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDOutlineItemIterator_next_Test {

    @Test
    public void happyPathNext() throws Exception {
        PDOutlineItem startingItem = new PDOutlineItem(); // TODO: Provide actual construction
        PDOutlineItem nextItem = new PDOutlineItem(); // TODO: Provide actual construction
        startingItem.insertSiblingAfter(nextItem);
        PDOutlineItemIterator iterator = new PDOutlineItemIterator(startingItem); // Assuming a valid iterator constructor
        PDOutlineItem result = iterator.next();
        Assertions.assertSame(nextItem, result); // Changed to assertSame for reference equality
    }

    @Test
    public void noSuchElementExceptionOnEmpty() throws Exception {
        PDOutlineItemIterator iterator = new PDOutlineItemIterator((PDOutlineItem) null); // Assuming a valid iterator constructor
        Assertions.assertThrows(NoSuchElementException.class, () -> iterator.next());
    }

    @Test
    public void firstCallReturnsStartingItem() throws Exception {
        PDOutlineItem startingItem = new PDOutlineItem(); // TODO: Provide actual construction
        PDOutlineItemIterator iterator = new PDOutlineItemIterator(startingItem); // Assuming a valid iterator constructor
        PDOutlineItem result = iterator.next();
        Assertions.assertSame(startingItem, result); // Changed to assertSame for reference equality
    }
}