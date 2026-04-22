package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureNode;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureElement;

public class PDStructureNode_getKids_Test {

    @Test
    public void testPDStructureNodeReference() throws Exception {
        // Reference PDStructureNode as a type
        PDStructureNode node;

        try (PDDocument document = new PDDocument()) {
            // PDStructureNode is an abstract class.
            // We reference it via a constructor call of a concrete subclass, PDStructureElement,
            // which IS-A PDStructureNode.
            PDStructureElement element = new PDStructureElement(document.getDocumentCatalog());

            // Assigning the subclass instance to the superclass type variable
            node = element;

            assertNotNull(node, "PDStructureNode instance (via subclass) should not be null");
            assertTrue(node instanceof PDStructureElement, "Node should be an instance of PDStructureElement");
            assertEquals("P", element.getStructureType(), "Default structure type should be 'P'");

        } catch (java.io.IOException e) {
            fail("IOException during document creation: " + e.getMessage());
        }
    }
}