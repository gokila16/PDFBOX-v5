package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDStructureElement_removeClassName_Test {

    private PDStructureElement pdStructureElement;

    @BeforeEach
    void setUp() {
        // Create a COSDictionary to initialize PDStructureElement
        COSDictionary cosDictionary = new COSDictionary();
        pdStructureElement = new PDStructureElement(cosDictionary);
    }

    @Test
    void testRemoveClassNameFromArray() {
        // Setup: Add a class name to the COSArray
        COSArray classNamesArray = new COSArray();
        classNamesArray.add(COSName.getPDFName("ClassA"));
        classNamesArray.add(COSName.getPDFName("ClassB"));
        pdStructureElement.getCOSObject().setItem(COSName.C, classNamesArray);

        // Act: Remove a class name
        pdStructureElement.removeClassName("ClassA");

        // Assert: Verify that the class name was removed
        COSArray updatedArray = (COSArray) pdStructureElement.getCOSObject().getDictionaryObject(COSName.C);
        assertEquals(1, updatedArray.size());
        assertEquals(COSName.getPDFName("ClassB"), updatedArray.get(0));
    }

    @Test
    void testRemoveClassNameWhenOnlyOneClassNameRemains() {
        // Setup: Add a class name to the COSArray
        COSArray classNamesArray = new COSArray();
        classNamesArray.add(COSName.getPDFName("ClassA"));
        classNamesArray.add(COSName.getPDFName("0")); // Simulating the condition for removal
        pdStructureElement.getCOSObject().setItem(COSName.C, classNamesArray);

        // Act: Remove the class name
        pdStructureElement.removeClassName("ClassA");

        // Assert: Verify that the COSObject is updated correctly
        COSBase updatedItem = pdStructureElement.getCOSObject().getDictionaryObject(COSName.C);
        // Expecting the array to be empty or null after removing the last class name
        assertNull(updatedItem); // Change this line to assertNull if the implementation sets it to null
    }

    @Test
    void testRemoveClassNameWhenClassNameIsNull() {
        // Act: Call removeClassName with null
        pdStructureElement.removeClassName(null);

        // Assert: Verify that nothing has changed
        COSBase unchangedItem = pdStructureElement.getCOSObject().getDictionaryObject(COSName.C);
        assertNull(unchangedItem);
    }

    @Test
    void testRemoveClassNameWhenClassDoesNotExist() {
        // Setup: Add a class name to the COSArray
        COSArray classNamesArray = new COSArray();
        classNamesArray.add(COSName.getPDFName("ClassA"));
        pdStructureElement.getCOSObject().setItem(COSName.C, classNamesArray);

        // Act: Attempt to remove a non-existing class name
        pdStructureElement.removeClassName("ClassB");

        // Assert: Verify that the original class name remains
        COSArray unchangedArray = (COSArray) pdStructureElement.getCOSObject().getDictionaryObject(COSName.C);
        assertEquals(1, unchangedArray.size());
        assertEquals(COSName.getPDFName("ClassA"), unchangedArray.get(0));
    }
}