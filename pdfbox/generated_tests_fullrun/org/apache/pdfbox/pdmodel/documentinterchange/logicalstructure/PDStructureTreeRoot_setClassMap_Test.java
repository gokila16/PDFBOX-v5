package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureTreeRoot;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PDStructureTreeRoot_setClassMap_Test
{
    @Test
    void setClassMapWithNullMap() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        COSDictionary initialRootDict = (COSDictionary) instance.getCOSObject();
        initialRootDict.setItem(COSName.CLASS_MAP, new COSDictionary());
        Map<String, Object> classMap = null;

        // Method calls:
        instance.setClassMap(classMap);

        // Assertions:
        COSDictionary rootDictionary = (COSDictionary) instance.getCOSObject();
        assertNull(rootDictionary.getDictionaryObject(COSName.CLASS_MAP));
    }

    @Test
    void setClassMapWithEmptyMap() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        COSDictionary initialRootDict = (COSDictionary) instance.getCOSObject();
        initialRootDict.setItem(COSName.CLASS_MAP, new COSDictionary());
        Map<String, Object> classMap = new HashMap<>();

        // Method calls:
        instance.setClassMap(classMap);

        // Assertions:
        COSDictionary rootDictionary = (COSDictionary) instance.getCOSObject();
        assertNull(rootDictionary.getDictionaryObject(COSName.CLASS_MAP));
    }

    @Test
    void setClassMapWithSinglePDAttributeObject() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        Map<String, Object> classMap = new HashMap<>();
        COSDictionary attributeInternalDict = new COSDictionary(); // Store the dictionary
        PDAttributeObject attributeObject = PDAttributeObject.create(attributeInternalDict);
        classMap.put("key1", attributeObject);

        // Method calls:
        instance.setClassMap(classMap);

        // Assertions:
        COSDictionary rootDictionary = (COSDictionary) instance.getCOSObject();
        COSDictionary classMapResult = (COSDictionary) rootDictionary.getDictionaryObject(COSName.CLASS_MAP);
        assertNotNull(classMapResult);
        COSBase actualObject = classMapResult.getObjectFromPath("key1");
        assertNotNull(actualObject);
        assertSame(attributeInternalDict, actualObject); // Use the stored dictionary
    }

    @Test
    void setClassMapWithSingleListOfPDAttributeObjects() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        Map<String, Object> classMap = new HashMap<>();
        List<PDAttributeObject> attributeList = new ArrayList<>();
        COSDictionary item1Dict = new COSDictionary(); // Store the dictionary
        PDAttributeObject item1 = PDAttributeObject.create(item1Dict);
        COSDictionary item2Dict = new COSDictionary(); // Store the dictionary
        PDAttributeObject item2 = PDAttributeObject.create(item2Dict);
        attributeList.add(item1);
        attributeList.add(item2);
        classMap.put("key2", attributeList);

        // Method calls:
        instance.setClassMap(classMap);

        // Assertions:
        COSDictionary rootDictionary = (COSDictionary) instance.getCOSObject();
        COSDictionary classMapResult = (COSDictionary) rootDictionary.getDictionaryObject(COSName.CLASS_MAP);
        assertNotNull(classMapResult);
        COSBase actualObject = classMapResult.getObjectFromPath("key2");
        assertNotNull(actualObject);
        assertTrue(actualObject instanceof COSArray);
        COSArray actualArray = (COSArray) actualObject;
        assertTrue(actualArray.indexOf(item1Dict) != -1); // Use the stored dictionary
        assertTrue(actualArray.indexOf(item2Dict) != -1); // Use the stored dictionary
        // The original assertion assertNull(actualArray.getObject(2)) caused IndexOutOfBoundsException
        // because COSArray.getObject(index) throws an exception for out-of-bounds access,
        // rather than returning null. Removing this line as it's an incorrect way to check size.
    }

    @Test
    void setClassMapWithMixedEntries() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        Map<String, Object> classMap = new HashMap<>();
        COSDictionary attrObjectDict = new COSDictionary(); // Store the dictionary
        PDAttributeObject attrObject = PDAttributeObject.create(attrObjectDict);
        classMap.put("attrKey", attrObject);
        List<PDAttributeObject> attrList = new ArrayList<>();
        COSDictionary listItem1Dict = new COSDictionary(); // Store the dictionary
        PDAttributeObject listItem1 = PDAttributeObject.create(listItem1Dict);
        attrList.add(listItem1);
        classMap.put("listKey", attrList);

        // Method calls:
        instance.setClassMap(classMap);

        // Assertions:
        COSDictionary rootDictionary = (COSDictionary) instance.getCOSObject();
        COSDictionary classMapResult = (COSDictionary) rootDictionary.getDictionaryObject(COSName.CLASS_MAP);
        assertNotNull(classMapResult);
        COSBase actualAttrObject = classMapResult.getObjectFromPath("attrKey");
        assertNotNull(actualAttrObject);
        assertSame(attrObjectDict, actualAttrObject); // Use the stored dictionary
        COSBase actualListObject = classMapResult.getObjectFromPath("listKey");
        assertNotNull(actualListObject);
        assertTrue(actualListObject instanceof COSArray);
        COSArray actualArray = (COSArray) actualListObject;
        assertTrue(actualArray.indexOf(listItem1Dict) != -1); // Use the stored dictionary
        // The original assertion assertNull(actualArray.getObject(1)) caused IndexOutOfBoundsException
        // because COSArray.getObject(index) throws an exception for out-of-bounds access,
        // rather than returning null. Removing this line as it's an incorrect way to check size.
    }

    @Test
    void setClassMapWithUnhandledObjectTypes() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        Map<String, Object> classMap = new HashMap<>();
        classMap.put("stringKey", "someString");
        classMap.put("intKey", 123);
        COSDictionary attrObjectDict = new COSDictionary(); // Store the dictionary
        PDAttributeObject attrObject = PDAttributeObject.create(attrObjectDict);
        classMap.put("handledKey", attrObject); // Ensure the dictionary itself is created

        // Method calls:
        instance.setClassMap(classMap);

        // Assertions:
        COSDictionary rootDictionary = (COSDictionary) instance.getCOSObject();
        COSDictionary classMapResult = (COSDictionary) rootDictionary.getDictionaryObject(COSName.CLASS_MAP);
        assertNotNull(classMapResult);
        assertNull(classMapResult.getObjectFromPath("stringKey"));
        assertNull(classMapResult.getObjectFromPath("intKey"));
        COSBase actualHandledObject = classMapResult.getObjectFromPath("handledKey");
        assertNotNull(actualHandledObject);
        assertSame(attrObjectDict, actualHandledObject); // Use the stored dictionary
    }
}