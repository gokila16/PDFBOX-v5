package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class PDOutlineItemIterator_hasNext_Test {

    @Test
    void hasNextReturnsFalseWhenStartingItemIsNull() throws Exception {
        org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem startingItem = (org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem) null;
        org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItemIterator iterator = new org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItemIterator(startingItem);
        boolean result = iterator.hasNext();
        assertFalse(result);
    }

    @Test
    void hasNextReturnsTrueWhenCurrentItemIsNullAndStartingItemIsNotNull() throws Exception {
        org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem startingItem = new org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem();
        org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItemIterator iterator = new org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItemIterator(startingItem);
        boolean result = iterator.hasNext();
        assertTrue(result);
    }
}