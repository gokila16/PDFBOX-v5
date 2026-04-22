package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.ICOSVisitor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDStructureElement_removeAttribute_Test {

    private PDStructureElement pdStructureElement;
    private MockPDAttributeObject attributeObject;

    @BeforeEach
    void setUp() {
        // Create a COSDictionary to pass to the PDStructureElement constructor
        COSDictionary cosDictionary = new COSDictionary();
        pdStructureElement = new PDStructureElement(cosDictionary);
        
        // Create a mock attribute object
        attributeObject = new MockPDAttributeObject();
        
        // Set up the initial state of the PDStructureElement with a COSArray
        COSArray cosArray = new COSArray();
        cosArray.add(attributeObject.getCOSObject()); // Add the attribute object to the array
        cosArray.add(new COSObject(new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) {
                // No implementation needed for this test
            }
        })); // Add another object to ensure the array has more than one element
        pdStructureElement.getCOSObject().setItem(COSName.A, cosArray);
    }

    @Test
    void testRemoveAttribute_whenAttributeExistsInArray() {
        // Act
        pdStructureElement.removeAttribute(attributeObject);

        // Assert
        COSBase result = pdStructureElement.getCOSObject().getDictionaryObject(COSName.A);
        assertEquals(1, ((COSArray) result).size(), "The COSArray should have one element left after removal.");
        assertNull(attributeObject.getStructureElement(), "The structure element of the attribute object should be null after removal.");
    }

    @Test
    void testRemoveAttribute_whenAttributeIsDirectlySet() {
        // Arrange
        pdStructureElement.getCOSObject().setItem(COSName.A, attributeObject.getCOSObject());

        // Act
        pdStructureElement.removeAttribute(attributeObject);

        // Assert
        assertNull(pdStructureElement.getCOSObject().getDictionaryObject(COSName.A), "The attribute should be removed and set to null.");
        assertNull(attributeObject.getStructureElement(), "The structure element of the attribute object should be null after removal.");
    }

    // Mock implementation of PDAttributeObject
    private static class MockPDAttributeObject extends PDAttributeObject {
        private COSDictionary cosDictionary = new COSDictionary();

        public MockPDAttributeObject() {
            super(); // Call the superclass constructor
        }

        @Override
        public COSDictionary getCOSObject() {
            return cosDictionary;
        }

        @Override
        public PDStructureElement getStructureElement() {
            return null; // Return null for testing purposes
        }

        @Override
        public void accept(ICOSVisitor visitor) {
            // No implementation needed for this test
        }
    }
}