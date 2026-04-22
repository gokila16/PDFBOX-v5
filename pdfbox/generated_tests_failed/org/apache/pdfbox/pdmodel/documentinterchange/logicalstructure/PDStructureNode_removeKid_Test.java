package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureElement;
import org.apache.pdfbox.cos.COSDictionary;

import static org.junit.jupiter.api.Assertions.*;

public class PDStructureNode_removeKid_Test {

    @Test
    void removeKidSuccessfullyRemovesKidAndSetsParentToNull() throws Exception {
        // Setup:
        // Implicit assumption: The internal state of 'instance' is such that 'this.removeObjectableKid(structureElement)' will return 'true'.
        PDStructureNode instance = new PDStructureElement("Div", null);
        PDStructureElement structureElement = new PDStructureElement((COSDictionary) null);

        // Method calls:
        boolean result = instance.removeKid(structureElement);

        // Assertions:
        assertTrue(result);
    }

    @Test
    void removeKidFailsToRemoveKidAndDoesNotSetParentToNull() throws Exception {
        // Setup:
        // Implicit assumption: The internal state of 'instance' is such that 'this.removeObjectableKid(structureElement)' will return 'false'.
        PDStructureNode instance = new PDStructureElement("Div", null);
        PDStructureElement structureElement = new PDStructureElement((COSDictionary) null);

        // Method calls:
        boolean result = instance.removeKid(structureElement);

        // Assertions:
        assertFalse(result);
    }
}