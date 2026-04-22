package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PDStructureElement_addClassName_Test {

    private PDStructureElement pdStructureElement;

    @BeforeEach
    void setUp() {
        // Create a COSDictionary to pass to the PDStructureElement constructor
        COSDictionary cosDictionary = new COSDictionary();
        pdStructureElement = new PDStructureElement(cosDictionary);
    }

    @Test
    void testAddClassName_WithValidClassName() {
        String className = "exampleClass";
        pdStructureElement.addClassName(className);

        COSBase cosObject = pdStructureElement.getCOSObject().getDictionaryObject(COSName.C);
        assertNotNull(cosObject, "COSObject should not be null after adding class name.");

        assertTrue(cosObject instanceof COSArray, "COSObject should be an instance of COSArray.");
        COSArray classArray = (COSArray) cosObject;

        // Verify that the class name was added
        assertTrue(classArray.size() >= 2, "The class array should have at least two elements.");
        COSBase classNameObject = classArray.get(classArray.size() - 2);
        assertTrue(classNameObject instanceof COSName, "The second to last element should be a COSName.");
        assertEquals(className, ((COSName) classNameObject).getName(), "The class name should be added to the array.");

        // Verify that the revision number was added
        assertEquals(pdStructureElement.getRevisionNumber(), ((COSInteger) classArray.get(classArray.size() - 1)).intValue(), "The revision number should match.");
    }

    @Test
    void testAddClassName_WithNullClassName() {
        pdStructureElement.addClassName(null);
        
        // Ensure that no class name is added when null is passed
        COSBase cosObject = pdStructureElement.getCOSObject().getDictionaryObject(COSName.C);
        assertNotNull(cosObject, "COSObject should not be null.");
        assertTrue(cosObject instanceof COSArray, "COSObject should be an instance of COSArray.");
        COSArray classArray = (COSArray) cosObject;

        // Verify that the array size remains unchanged
        assertEquals(0, classArray.size(), "The class array should be empty when null is passed.");
    }
}