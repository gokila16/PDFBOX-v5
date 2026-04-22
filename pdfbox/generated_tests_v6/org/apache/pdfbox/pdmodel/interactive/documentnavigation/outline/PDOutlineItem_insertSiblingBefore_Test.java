package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDNamedDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageXYZDestination;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDOutlineItem_insertSiblingBefore_Test {

    private PDOutlineItem currentNode = new PDOutlineItem(new PDNamedDestination()); // Provide proper construction

    @Test
    public void insertSiblingBefore_happyPath() throws IOException {
        PDOutlineItem newSibling = new PDOutlineItem(new PDNamedDestination()); // Provide proper construction
        PDOutlineNode parent = new PDOutlineNode(); // Provide proper construction
        currentNode.setParent(parent);
        currentNode.insertSiblingBefore(newSibling);
        Assertions.assertEquals(newSibling, currentNode.getPreviousSibling());
        Assertions.assertEquals(currentNode, newSibling.getNextSibling());
        Assertions.assertEquals(parent, newSibling.getParent());
    }

    @Test
    public void insertSiblingBefore_edgeCase() throws IOException {
        PDOutlineItem newSibling = new PDOutlineItem(new PDNamedDestination()); // Provide proper construction
        PDOutlineItem existingSibling = new PDOutlineItem(new PDNamedDestination()); // Provide proper construction
        PDOutlineNode parent = new PDOutlineNode(); // Provide proper construction
        existingSibling.setParent(parent);
        currentNode.setParent(parent);
        existingSibling.setNextSibling(currentNode);
        currentNode.setPreviousSibling(existingSibling);
        currentNode.insertSiblingBefore(newSibling);
        Assertions.assertEquals(newSibling, existingSibling.getNextSibling());
        Assertions.assertEquals(currentNode, newSibling.getNextSibling());
        Assertions.assertEquals(existingSibling, newSibling.getPreviousSibling());
    }

    @Test
    public void insertSiblingBefore_illegalArgumentException() throws Exception {
        PDOutlineItem newSibling = new PDOutlineItem(new PDNamedDestination()); // Provide proper construction
        PDOutlineItem existingSibling = new PDOutlineItem(new PDNamedDestination()); // Provide proper construction
        existingSibling.setPreviousSibling(newSibling); // Making newSibling part of a list
        Assertions.assertThrows(IllegalArgumentException.class, () -> currentNode.insertSiblingBefore(newSibling));
    }
}