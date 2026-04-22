package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDStructureElement_getAttributes_Test {

    @Test
    void testGetAttributes_withCOSArray() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        PDStructureElement structureElement = new PDStructureElement(cosDictionary);
        COSArray cosArray = new COSArray();
        COSDictionary attributeDict = new COSDictionary();
        attributeDict.setItem(COSName.A, new COSInteger(1L, false)); // Use long and boolean for COSInteger
        cosArray.add(attributeDict);
        structureElement.getCOSObject().setItem(COSName.A, cosArray);

        // Act
        Revisions<PDAttributeObject> attributes = structureElement.getAttributes();

        // Assert
        assertNotNull(attributes, "Attributes should not be null");
        assertEquals(1, attributes.size(), "There should be one attribute object");
        assertEquals(1, attributes.getRevisionNumber(attributes.get(0)), "Revision number should match");
    }

    @Test
    void testGetAttributes_withCOSDictionary() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        PDStructureElement structureElement = new PDStructureElement(cosDictionary);
        COSDictionary attributeDict = new COSDictionary();
        attributeDict.setItem(COSName.A, new COSInteger(2L, false)); // Use long and boolean for COSInteger
        structureElement.getCOSObject().setItem(COSName.A, attributeDict);

        // Act
        Revisions<PDAttributeObject> attributes = structureElement.getAttributes();

        // Assert
        assertNotNull(attributes, "Attributes should not be null");
        assertEquals(1, attributes.size(), "There should be one attribute object");
        assertEquals(2, attributes.getRevisionNumber(attributes.get(0)), "Revision number should match");
    }

    // Additional test cases can be added here to cover more scenarios
}