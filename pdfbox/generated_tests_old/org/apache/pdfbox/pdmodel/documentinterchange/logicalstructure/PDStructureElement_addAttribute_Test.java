package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureElement;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Concrete subclass of PDStructureNode for testing purposes
class TestStructureNode extends PDStructureNode {
    public TestStructureNode() {
        super(); // Call the superclass constructor
    }
}

// Concrete subclass of PDAttributeObject for testing purposes
class TestAttributeObject extends PDAttributeObject {
    public TestAttributeObject() {
        super(); // Call the superclass constructor
    }
}

public class PDStructureElement_addAttribute_Test {

    private PDStructureElement structureElement;
    private TestAttributeObject attributeObject;

    @BeforeEach
    void setUp() {
        // Create a concrete instance of PDStructureNode
        TestStructureNode parentNode = new TestStructureNode();
        structureElement = new PDStructureElement("TestElement", parentNode);
        attributeObject = new TestAttributeObject();
    }

    @Test
    void testAddAttribute_NewAttribute() {
        // Arrange
        attributeObject.setStructureElement(structureElement);

        // Act
        structureElement.addAttribute(attributeObject);

        // Assert
        COSBase cosBase = structureElement.getCOSObject().getDictionaryObject(COSName.A);
        assertTrue(cosBase instanceof COSArray, "Expected COSBase to be an instance of COSArray");

        COSArray array = (COSArray) cosBase;
        assertEquals(2, array.size(), "Expected array size to be 2 after adding attribute");
        assertEquals(attributeObject, array.get(0), "Expected the first element to be the added attributeObject");
        assertEquals(COSInteger.get(structureElement.getRevisionNumber()), array.get(1), "Expected the second element to be the revision number");
    }

    @Test
    void testAddAttribute_ExistingAttribute() {
        // Arrange
        TestAttributeObject existingAttribute = new TestAttributeObject();
        existingAttribute.setStructureElement(structureElement);
        structureElement.addAttribute(existingAttribute);

        // Act
        structureElement.addAttribute(attributeObject);

        // Assert
        COSBase cosBase = structureElement.getCOSObject().getDictionaryObject(COSName.A);
        assertTrue(cosBase instanceof COSArray, "Expected COSBase to be an instance of COSArray");

        COSArray array = (COSArray) cosBase;
        assertEquals(4, array.size(), "Expected array size to be 4 after adding second attribute");
        assertEquals(existingAttribute, array.get(0), "Expected the first element to be the existing attributeObject");
        assertEquals(attributeObject, array.get(1), "Expected the second element to be the newly added attributeObject");
        assertEquals(COSInteger.get(structureElement.getRevisionNumber()), array.get(2), "Expected the third element to be the revision number");
    }
}