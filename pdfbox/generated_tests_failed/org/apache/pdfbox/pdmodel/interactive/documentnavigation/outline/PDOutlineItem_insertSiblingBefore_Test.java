package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineNode;
import java.lang.IllegalArgumentException;

public class PDOutlineItem_insertSiblingBefore_Test {

    @Test
    public void insertSiblingBefore_newSiblingHasPrevious_throwsIllegalArgumentException() {
        // Setup:
        PDOutlineItem receiver = new PDOutlineItem();
        PDOutlineItem newSibling = new PDOutlineItem();
        PDOutlineItem existingPrevious = new PDOutlineItem();
        newSibling.setPreviousSibling(existingPrevious);
        existingPrevious.setNextSibling(newSibling);

        // Method calls:
        Assertions.assertThrows(IllegalArgumentException.class, () -> receiver.insertSiblingBefore(newSibling));
    }

    @Test
    public void insertSiblingBefore_newSiblingHasNext_throwsIllegalArgumentException() {
        // Setup:
        PDOutlineItem receiver = new PDOutlineItem();
        PDOutlineItem newSibling = new PDOutlineItem();
        PDOutlineItem existingNext = new PDOutlineItem();
        newSibling.setNextSibling(existingNext);
        existingNext.setPreviousSibling(newSibling);

        // Method calls:
        Assertions.assertThrows(IllegalArgumentException.class, () -> receiver.insertSiblingBefore(newSibling));
    }

    @Test
    public void insertSiblingBefore_receiverHasPreviousSibling_insertsBetweenPreviousAndReceiver() throws Exception {
        // Setup:
        PDOutlineNode parent = new PDOutlineItem(); // Fix: PDOutlineNode is abstract, use PDOutlineItem
        PDOutlineItem receiver = new PDOutlineItem();
        PDOutlineItem newSibling = new PDOutlineItem();
        PDOutlineItem previousOfReceiver = new PDOutlineItem();

        // Establish previousOfReceiver as the first child of parent
        parent.addFirst(previousOfReceiver);
        // Establish receiver as the next sibling of previousOfReceiver
        // This also sets receiver's parent to 'parent' and previousSibling to 'previousOfReceiver'
        previousOfReceiver.insertSiblingAfter(receiver);

        // Ensure newSibling is a single node
        newSibling.setPreviousSibling((PDOutlineItem) null);
        newSibling.setNextSibling((PDOutlineItem) null);

        // Method calls:
        receiver.insertSiblingBefore(newSibling);

        // Assertions:
        Assertions.assertSame(parent, newSibling.getParent());
        Assertions.assertSame(previousOfReceiver, newSibling.getPreviousSibling());
        Assertions.assertSame(receiver, newSibling.getNextSibling());
        Assertions.assertSame(newSibling, receiver.getPreviousSibling());
        Assertions.assertSame(newSibling, previousOfReceiver.getNextSibling());
        // Assert that previousOfReceiver is still the first child (by checking its previous sibling)
        Assertions.assertNull(previousOfReceiver.getPreviousSibling());
    }

    @Test
    public void insertSiblingBefore_receiverIsFirstChild_updatesParentFirstChild() throws Exception {
        // Setup:
        PDOutlineNode parent = new PDOutlineItem(); // Fix: PDOutlineNode is abstract, use PDOutlineItem
        PDOutlineItem receiver = new PDOutlineItem();
        PDOutlineItem newSibling = new PDOutlineItem();

        // Establish receiver as the first child of parent
        parent.addFirst(receiver);

        // Ensure newSibling is a single node
        newSibling.setPreviousSibling((PDOutlineItem) null);
        newSibling.setNextSibling((PDOutlineItem) null);

        // Method calls:
        receiver.insertSiblingBefore(newSibling);

        // Assertions:
        Assertions.assertSame(parent, newSibling.getParent());
        Assertions.assertNull(newSibling.getPreviousSibling()); // newSibling should now be the first child
        Assertions.assertSame(receiver, newSibling.getNextSibling());
        Assertions.assertSame(newSibling, receiver.getPreviousSibling());
    }

    @Test
    public void insertSiblingBefore_receiverIsRootAndNoPrevious_insertsWithoutParentInteraction() throws Exception {
        // Setup:
        PDOutlineItem receiver = new PDOutlineItem();
        PDOutlineItem newSibling = new PDOutlineItem();
        receiver.setParent((PDOutlineNode) null); // Explicitly ensure no parent
        receiver.setPreviousSibling((PDOutlineItem) null); // Explicitly ensure no previous sibling
        newSibling.setPreviousSibling((PDOutlineItem) null); // Ensure newSibling is a single node
        newSibling.setNextSibling((PDOutlineItem) null);

        // Method calls:
        receiver.insertSiblingBefore(newSibling);

        // Assertions:
        Assertions.assertNull(newSibling.getParent());
        Assertions.assertNull(newSibling.getPreviousSibling());
        Assertions.assertSame(receiver, newSibling.getNextSibling());
        Assertions.assertSame(newSibling, receiver.getPreviousSibling());
    }
}