package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

class PDStructureTreeRoot_getClassMap_Test {

    private PDStructureTreeRoot pdStructureTreeRoot;

    @BeforeEach
    void setUp() {
        pdStructureTreeRoot = new PDStructureTreeRoot();
    }

    @Test
    void testGetClassMap_WithValidClassMap() {
        // Arrange
        COSDictionary classMapDictionary = new COSDictionary();
        COSDictionary attributeDict = new COSDictionary();
        attributeDict.setItem(COSName.TYPE, COSName.getPDFName("AttributeType"));
        classMapDictionary.setItem(COSName.getPDFName("AttributeName"), attributeDict);
        
        COSArray array = new COSArray();
        COSDictionary arrayItem1 = new COSDictionary();
        arrayItem1.setItem(COSName.TYPE, COSName.getPDFName("ArrayItemType"));
        array.add(arrayItem1);
        
        classMapDictionary.setItem(COSName.getPDFName("AttributeList"), array);
        
        // Mocking the getCOSObject method to return a dictionary with our test data
        pdStructureTreeRoot.setCOSObject(classMapDictionary); // Ensure setCOSObject is valid

        // Act
        Map<String, Object> resultClassMap = pdStructureTreeRoot.getClassMap();

        // Assert
        assertEquals(2, resultClassMap.size(), "ClassMap should contain two entries.");
        assertTrue(resultClassMap.containsKey("AttributeName"), "ClassMap should contain 'AttributeName'.");
        assertTrue(resultClassMap.containsKey("AttributeList"), "ClassMap should contain 'AttributeList'.");

        // Verify the attribute object
        PDAttributeObject attributeObject = (PDAttributeObject) resultClassMap.get("AttributeName");
        assertEquals("AttributeType", attributeObject.getCOSObject().getDictionaryObject(COSName.TYPE).getName(), "AttributeType should match.");

        // Verify the list of attribute objects
        List<PDAttributeObject> attributeList = (List<PDAttributeObject>) resultClassMap.get("AttributeList");
        assertEquals(1, attributeList.size(), "AttributeList should contain one item.");
        assertEquals("ArrayItemType", attributeList.get(0).getCOSObject().getDictionaryObject(COSName.TYPE).getName(), "ArrayItemType should match.");
    }

    @Test
    void testGetClassMap_WithEmptyClassMap() {
        // Arrange
        pdStructureTreeRoot.setCOSObject(new COSDictionary()); // Ensure setCOSObject is valid

        // Act
        Map<String, Object> resultClassMap = pdStructureTreeRoot.getClassMap();

        // Assert
        assertTrue(resultClassMap.isEmpty(), "ClassMap should be empty when no entries are present.");
    }
}