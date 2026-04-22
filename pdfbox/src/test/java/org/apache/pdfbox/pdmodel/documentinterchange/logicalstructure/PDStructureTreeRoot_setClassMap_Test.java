package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDAttributeObject;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PDStructureTreeRoot_setClassMap_Test
{
    @Test
    public void setClassMap_nullMap_removesClassMap() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        Map<String, Object> initialMap = new HashMap<>();
        initialMap.put("dummy", PDAttributeObject.create(new COSDictionary()));
        instance.setClassMap(initialMap);

        // Method calls:
        instance.setClassMap((Map<String, Object>) null);

        // Assertions:
        Map<String, Object> resultClassMap = instance.getClassMap();
        assertNotNull(resultClassMap);
        assertTrue(resultClassMap.isEmpty());
    }

    @Test
    public void setClassMap_emptyMap_removesClassMap() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        Map<String, Object> initialMap = new HashMap<>();
        initialMap.put("dummy", PDAttributeObject.create(new COSDictionary()));
        instance.setClassMap(initialMap);
        Map<String, Object> classMap = new HashMap<>();

        // Method calls:
        instance.setClassMap(classMap);

        // Assertions:
        Map<String, Object> resultClassMap = instance.getClassMap();
        assertNotNull(resultClassMap);
        assertTrue(resultClassMap.isEmpty());
    }

    @Test
    public void setClassMap_mapWithPDAttributeObject_setsItemCorrectly() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        Map<String, Object> classMap = new HashMap<>();
        COSDictionary attrDict = new COSDictionary();
        attrDict.setString(COSName.TYPE, "TestType");
        PDAttributeObject pdAttrObject = PDAttributeObject.create(attrDict);
        classMap.put("TestKey", pdAttrObject);

        // Method calls:
        instance.setClassMap(classMap);

        // Assertions:
        Map<String, Object> resultClassMap = instance.getClassMap();
        assertNotNull(resultClassMap);
        assertEquals(1, resultClassMap.size());
        assertTrue(resultClassMap.containsKey("TestKey"));
        Object retrievedObject = resultClassMap.get("TestKey");
        assertNotNull(retrievedObject);
        assertTrue(retrievedObject instanceof PDAttributeObject);
    }

    @Test
    public void setClassMap_mapWithListOfPDAttributeObject_setsItemCorrectly() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        Map<String, Object> classMap = new HashMap<>();
        COSDictionary attrDict1 = new COSDictionary();
        attrDict1.setString(COSName.TYPE, "Type1");
        PDAttributeObject pdAttrObject1 = PDAttributeObject.create(attrDict1);
        COSDictionary attrDict2 = new COSDictionary();
        attrDict2.setString(COSName.TYPE, "Type2");
        PDAttributeObject pdAttrObject2 = PDAttributeObject.create(attrDict2);
        List<PDAttributeObject> pdAttrList = new ArrayList<>();
        pdAttrList.add(pdAttrObject1);
        pdAttrList.add(pdAttrObject2);
        classMap.put("TestListKey", pdAttrList);

        // Method calls:
        instance.setClassMap(classMap);

        // Assertions:
        Map<String, Object> resultClassMap = instance.getClassMap();
        assertNotNull(resultClassMap);
        assertEquals(1, resultClassMap.size());
        assertTrue(resultClassMap.containsKey("TestListKey"));
        Object retrievedObject = resultClassMap.get("TestListKey");
        assertNotNull(retrievedObject);
        assertTrue(retrievedObject instanceof List);
        List<?> retrievedList = (List<?>) retrievedObject;
        assertEquals(2, retrievedList.size());
        assertTrue(retrievedList.get(0) instanceof PDAttributeObject);
        assertTrue(retrievedList.get(1) instanceof PDAttributeObject);
    }

    @Test
    public void setClassMap_mapWithMixedValidObjects_setsAllItemsCorrectly() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        Map<String, Object> classMap = new HashMap<>();
        COSDictionary attrDict = new COSDictionary();
        attrDict.setString(COSName.TYPE, "SingleAttr");
        PDAttributeObject pdAttrObject = PDAttributeObject.create(attrDict);
        classMap.put("AttrKey", pdAttrObject);
        COSDictionary listAttrDict1 = new COSDictionary();
        listAttrDict1.setString(COSName.TYPE, "ListAttr1");
        PDAttributeObject listPdAttrObject1 = PDAttributeObject.create(listAttrDict1);
        List<PDAttributeObject> pdAttrList = new ArrayList<>();
        pdAttrList.add(listPdAttrObject1);
        classMap.put("ListKey", pdAttrList);

        // Method calls:
        instance.setClassMap(classMap);

        // Assertions:
        Map<String, Object> resultClassMap = instance.getClassMap();
        assertNotNull(resultClassMap);
        assertEquals(2, resultClassMap.size());
        assertTrue(resultClassMap.containsKey("AttrKey"));
        assertTrue(resultClassMap.containsKey("ListKey"));

        // Check AttrKey
        Object retrievedAttr = resultClassMap.get("AttrKey");
        assertTrue(retrievedAttr instanceof PDAttributeObject);

        // Check ListKey
        Object retrievedList = resultClassMap.get("ListKey");
        assertTrue(retrievedList instanceof List);
        assertEquals(1, ((List<?>) retrievedList).size());
    }

    @Test
    public void setClassMap_mapWithUnsupportedObject_ignoresEntry() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        Map<String, Object> classMap = new HashMap<>();
        classMap.put("UnsupportedKey", "SomeString");
        classMap.put("AnotherUnsupportedKey", 123);
        COSDictionary validAttrDict = new COSDictionary();
        validAttrDict.setString(COSName.TYPE, "ValidType");
        PDAttributeObject validPdAttrObject = PDAttributeObject.create(validAttrDict);
        classMap.put("ValidKey", validPdAttrObject);

        // Method calls:
        instance.setClassMap(classMap);

        // Assertions:
        Map<String, Object> resultClassMap = instance.getClassMap();
        assertNotNull(resultClassMap);
        assertEquals(1, resultClassMap.size());
        assertTrue(resultClassMap.containsKey("ValidKey"));
        assertFalse(resultClassMap.containsKey("UnsupportedKey"));
        assertFalse(resultClassMap.containsKey("AnotherUnsupportedKey"));
        Object retrievedValidAttr = resultClassMap.get("ValidKey");
        assertTrue(retrievedValidAttr instanceof PDAttributeObject);
    }
}