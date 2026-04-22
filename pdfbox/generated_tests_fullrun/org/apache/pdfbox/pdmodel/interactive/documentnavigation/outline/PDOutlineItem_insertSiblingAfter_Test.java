package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineNode;

public class PDOutlineItem_insertSiblingAfter_Test {

    @Test
    public void insertSiblingAfterThrowsExceptionWhenNewSiblingHasPrevious() throws Exception {
        // Setup:
        PDOutlineItem item1 = new PDOutlineItem(new COSDictionary());
        PDOutlineItem item2 = new PDOutlineItem(new COSDictionary());
        PDOutlineItem newSibling = new PDOutlineItem(new COSDictionary());
        item1.setNextSibling(newSibling);
        newSibling.setPreviousSibling(item1);
        // Method calls:
        Assertions.assertThrows(IllegalArgumentException.class, () -> item2.insertSiblingAfter(newSibling));
    }

    @Test
    public void insertSiblingAfterThrowsExceptionWhenNewSiblingHasNext() throws Exception {
        // Setup:
        PDOutlineItem item1 = new PDOutlineItem(new COSDictionary());
        PDOutlineItem item2 = new PDOutlineItem(new COSDictionary());
        PDOutlineItem newSibling = new PDOutlineItem(new COSDictionary());
        newSibling.setNextSibling(item1);
        item1.setPreviousSibling(newSibling);
        // Method calls:
        Assertions.assertThrows(IllegalArgumentException.class, () -> item2.insertSiblingAfter(newSibling));
    }

    @Test
    public void insertSiblingAfterWithExistingNextSibling() throws Exception {
        // Setup:
        PDOutlineItem current = new PDOutlineItem(new COSDictionary());
        PDOutlineItem oldNext = new PDOutlineItem(new COSDictionary());
        PDOutlineItem newSibling = new PDOutlineItem(new COSDictionary());
        PDOutlineNode parent = new PDOutlineItem(new COSDictionary()); // Using PDOutlineItem as a concrete PDOutlineNode
        current.setNextSibling(oldNext);
        oldNext.setPreviousSibling(current);
        current.setParent(parent);
        oldNext.setParent(parent);
        newSibling.setPreviousSibling(null); // Ensure newSibling is a single node
        newSibling.setNextSibling(null);     // Ensure newSibling is a single node
        // Method calls:
        current.insertSiblingAfter(newSibling);
        // Assertions:
        Assertions.assertEquals(newSibling, current.getNextSibling());
        Assertions.assertEquals(current, newSibling.getPreviousSibling());
        Assertions.assertEquals(oldNext, newSibling.getNextSibling());
        Assertions.assertEquals(newSibling, oldNext.getPreviousSibling());
        Assertions.assertEquals(parent, newSibling.getParent());
    }

    @Test
    public void insertSiblingAfterAsLastChildOfParent() throws Exception {
        // Setup:
        PDOutlineItem current = new PDOutlineItem(new COSDictionary());
        PDOutlineItem newSibling = new PDOutlineItem(new COSDictionary());
        PDOutlineNode parent = new PDOutlineItem(new COSDictionary()); // Using PDOutlineItem as a concrete PDOutlineNode
        current.setParent(parent);
        current.setNextSibling(null); // Explicitly ensure no next sibling
        newSibling.setPreviousSibling(null); // Ensure newSibling is a single node
        newSibling.setNextSibling(null);     // Ensure newSibling is a single node
        // Method calls:
        current.insertSiblingAfter(newSibling);
        // Assertions:
        Assertions.assertEquals(newSibling, current.getNextSibling());
        Assertions.assertEquals(current, newSibling.getPreviousSibling());
        Assertions.assertNull(newSibling.getNextSibling());
        Assertions.assertEquals(parent, newSibling.getParent());
    }

    @Test
    public void insertSiblingAfterAsDetachedNode() throws Exception {
        // Setup:
        PDOutlineItem current = new PDOutlineItem(new COSDictionary());
        PDOutlineItem newSibling = new PDOutlineItem(new COSDictionary());
        current.setParent(null); // Explicitly ensure no parent
        current.setNextSibling(null); // Explicitly ensure no next sibling
        newSibling.setPreviousSibling(null); // Ensure newSibling is a single node
        newSibling.setNextSibling(null);     // Ensure newSibling is a single node
        // Method calls:
        current.insertSiblingAfter(newSibling);
        // Assertions:
        Assertions.assertEquals(newSibling, current.getNextSibling());
        Assertions.assertEquals(current, newSibling.getPreviousSibling());
        Assertions.assertNull(newSibling.getNextSibling());
        Assertions.assertNull(newSibling.getParent());
    }
}