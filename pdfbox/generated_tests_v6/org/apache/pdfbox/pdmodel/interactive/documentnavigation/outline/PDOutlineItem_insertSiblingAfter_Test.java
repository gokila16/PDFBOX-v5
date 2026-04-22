package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDOutlineItem_insertSiblingAfter_Test {

    @Test
    public void insertSiblingAfter_happyPath() throws Exception {
        PDOutlineNode parentNode = new PDOutlineNode() {
            // Anonymous subclass to instantiate abstract class
            @Override
            public void addFirst(PDOutlineItem newChild) {}

            @Override
            public void addLast(PDOutlineItem newChild) {}

            @Override
            public void closeNode() {}

            @Override
            public void openNode() {}
        };
        PDOutlineItem currentItem = new PDOutlineItem(new COSDictionary());
        PDOutlineItem newSibling = new PDOutlineItem(new COSDictionary());
        parentNode.addLast(currentItem);
        
        PDOutlineItem nextSibling = currentItem.getNextSibling();
        currentItem.insertSiblingAfter(newSibling);
        
        Assertions.assertEquals(newSibling, currentItem.getNextSibling());
        Assertions.assertEquals(currentItem, newSibling.getPreviousSibling());
    }

    @Test
    public void insertSiblingAfter_edgeCase_noNextSibling() throws Exception {
        PDOutlineNode parentNode = new PDOutlineNode() {
            // Anonymous subclass to instantiate abstract class
            @Override
            public void addFirst(PDOutlineItem newChild) {}

            @Override
            public void addLast(PDOutlineItem newChild) {}

            @Override
            public void closeNode() {}

            @Override
            public void openNode() {}
        };
        PDOutlineItem currentItem = new PDOutlineItem(new COSDictionary());
        PDOutlineItem newSibling = new PDOutlineItem(new COSDictionary());
        parentNode.addLast(currentItem);
        
        currentItem.insertSiblingAfter(newSibling);
        
        Assertions.assertEquals(newSibling, currentItem.getNextSibling());
        Assertions.assertEquals(currentItem, newSibling.getPreviousSibling());
    }

    @Test
    public void insertSiblingAfter_throwsIllegalArgumentException_whenSiblingIsPartOfAList() {
        PDOutlineItem existingSibling = new PDOutlineItem(new COSDictionary());
        PDOutlineItem newSibling = new PDOutlineItem(new COSDictionary());
        existingSibling.setNextSibling(newSibling);
        
        Assertions.assertThrows(IllegalArgumentException.class, () -> newSibling.insertSiblingAfter(existingSibling));
    }
}