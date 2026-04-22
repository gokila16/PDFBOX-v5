package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.PDStructureTreeRoot;
import org.apache.pdfbox.pdmodel.common.PDAttributeObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDStructureTreeRoot_getClassMap_Test
{
    @Test
    void getClassMapReturnsEmptyMapWhenClassMapDictionaryIsNull() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        // The internal dictionary of 'instance' will not contain COSName.CLASS_MAP by default.

        // Method calls:
        Map<String, Object> result = instance.getClassMap();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    void getClassMapReturnsEmptyMapWhenClassMapDictionaryIsEmpty() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        COSDictionary rootDictionary = (COSDictionary) instance.getCOSObject();
        COSDictionary classMapDictionary = new COSDictionary();
        rootDictionary.setItem(COSName.CLASS_MAP, classMapDictionary);

        // Method calls:
        Map<String, Object> result = instance.getClassMap();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    void getClassMapReturnsMapWithDirectCOSDictionaryEntry() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        COSDictionary rootDictionary = (COSDictionary) instance.getCOSObject();
        COSDictionary classMapDictionary = new COSDictionary();
        COSDictionary innerDictionary = new COSDictionary();
        COSName key1 = new COSName("Key1");
        classMapDictionary.setItem(key1, innerDictionary);
        rootDictionary.setItem(COSName.CLASS_MAP, classMapDictionary);

        // Method calls:
        Map<String, Object> result = instance.getClassMap();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertTrue(result.containsKey("Key1"));
        Assertions.assertTrue(result.get("Key1") instanceof PDAttributeObject);
    }

    @Test
    void getClassMapReturnsMapWithIndirectCOSDictionaryEntry() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        COSDictionary rootDictionary = (COSDictionary) instance.getCOSObject();
        COSDictionary classMapDictionary = new COSDictionary();
        COSDictionary innerDictionary = new COSDictionary();
        COSObject cosObject = new COSObject(innerDictionary);
        COSName key1 = new COSName("Key1");
        classMapDictionary.setItem(key1, cosObject);
        rootDictionary.setItem(COSName.CLASS_MAP, classMapDictionary);

        // Method calls:
        Map<String, Object> result = instance.getClassMap();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertTrue(result.containsKey("Key1"));
        Assertions.assertTrue(result.get("Key1") instanceof PDAttributeObject);
    }

    @Test
    void getClassMapReturnsMapWithCOSArrayOfCOSDictionaries() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        COSDictionary rootDictionary = (COSDictionary) instance.getCOSObject();
        COSDictionary classMapDictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        COSDictionary dict1 = new COSDictionary();
        COSDictionary dict2 = new COSDictionary();
        cosArray.add(dict1);
        cosArray.add(dict2);
        COSName key1 = new COSName("Key1");
        classMapDictionary.setItem(key1, cosArray);
        rootDictionary.setItem(COSName.CLASS_MAP, classMapDictionary);

        // Method calls:
        Map<String, Object> result = instance.getClassMap();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertTrue(result.containsKey("Key1"));
        Assertions.assertTrue(result.get("Key1") instanceof List);
        List<?> list = (List<?>) result.get("Key1");
        Assertions.assertEquals(2, list.size());
        Assertions.assertTrue(list.get(0) instanceof PDAttributeObject);
        Assertions.assertTrue(list.get(1) instanceof PDAttributeObject);
    }

    @Test
    void getClassMapReturnsMapWithCOSArrayOfMixedTypes() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        COSDictionary rootDictionary = (COSDictionary) instance.getCOSObject();
        COSDictionary classMapDictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        COSDictionary dict1 = new COSDictionary();
        COSName nonDict = new COSName("NonDictionary");
        cosArray.add(dict1);
        cosArray.add(nonDict);
        COSName key1 = new COSName("Key1");
        classMapDictionary.setItem(key1, cosArray);
        rootDictionary.setItem(COSName.CLASS_MAP, classMapDictionary);

        // Method calls:
        Map<String, Object> result = instance.getClassMap();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertTrue(result.containsKey("Key1"));
        Assertions.assertTrue(result.get("Key1") instanceof List);
        List<?> list = (List<?>) result.get("Key1");
        Assertions.assertEquals(1, list.size());
        Assertions.assertTrue(list.get(0) instanceof PDAttributeObject);
    }

    @Test
    void getClassMapReturnsMapWithCOSArrayOfIndirectCOSDictionaries() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        COSDictionary rootDictionary = (COSDictionary) instance.getCOSObject();
        COSDictionary classMapDictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        COSDictionary dict1 = new COSDictionary();
        COSDictionary dict2 = new COSDictionary();
        COSObject cosObject1 = new COSObject(dict1);
        COSObject cosObject2 = new COSObject(dict2);
        cosArray.add(cosObject1);
        cosArray.add(cosObject2);
        COSName key1 = new COSName("Key1");
        classMapDictionary.setItem(key1, cosArray);
        rootDictionary.setItem(COSName.CLASS_MAP, classMapDictionary);

        // Method calls:
        Map<String, Object> result = instance.getClassMap();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertTrue(result.containsKey("Key1"));
        Assertions.assertTrue(result.get("Key1") instanceof List);
        List<?> list = (List<?>) result.get("Key1");
        Assertions.assertEquals(2, list.size());
        Assertions.assertTrue(list.get(0) instanceof PDAttributeObject);
        Assertions.assertTrue(list.get(1) instanceof PDAttributeObject);
    }

    @Test
    void getClassMapReturnsMapWithEmptyCOSArray() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        COSDictionary rootDictionary = (COSDictionary) instance.getCOSObject();
        COSDictionary classMapDictionary = new COSDictionary();
        COSArray cosArray = new COSArray(); // Empty array
        COSName key1 = new COSName("Key1");
        classMapDictionary.setItem(key1, cosArray);
        rootDictionary.setItem(COSName.CLASS_MAP, classMapDictionary);

        // Method calls:
        Map<String, Object> result = instance.getClassMap();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertTrue(result.containsKey("Key1"));
        Assertions.assertTrue(result.get("Key1") instanceof List);
        List<?> list = (List<?>) result.get("Key1");
        Assertions.assertTrue(list.isEmpty());
    }

    @Test
    void getClassMapSkipsNonDictionaryAndNonArrayEntries() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        COSDictionary rootDictionary = (COSDictionary) instance.getCOSObject();
        COSDictionary classMapDictionary = new COSDictionary();
        COSName key1 = new COSName("Key1");
        COSName nonDictOrArray = new COSName("SomeValue");
        classMapDictionary.setItem(key1, nonDictOrArray);
        rootDictionary.setItem(COSName.CLASS_MAP, classMapDictionary);

        // Method calls:
        Map<String, Object> result = instance.getClassMap();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    void getClassMapHandlesMultipleEntryTypes() throws Exception
    {
        // Setup:
        PDStructureTreeRoot instance = new PDStructureTreeRoot();
        COSDictionary rootDictionary = (COSDictionary) instance.getCOSObject();
        COSDictionary classMapDictionary = new COSDictionary();

        // Direct COSDictionary (Key1)
        COSDictionary directDict = new COSDictionary();
        COSName key1 = new COSName("Key1");
        classMapDictionary.setItem(key1, directDict);

        // Indirect COSDictionary (Key2)
        COSDictionary indirectDict = new COSDictionary();
        COSObject indirectCosObject = new COSObject(indirectDict);
        COSName key2 = new COSName("Key2");
        classMapDictionary.setItem(key2, indirectCosObject);

        // COSArray of COSDictionaries (Key3)
        COSArray arrayWithDicts = new COSArray();
        COSDictionary arrayDict1 = new COSDictionary();
        COSDictionary arrayDict2 = new COSDictionary();
        arrayWithDicts.add(arrayDict1);
        arrayWithDicts.add(arrayDict2);
        COSName key3 = new COSName("Key3");
        classMapDictionary.setItem(key3, arrayWithDicts);

        // COSArray of mixed types (one dict, one non-dict) (Key4)
        COSArray arrayWithMixed = new COSArray();
        COSDictionary mixedArrayDict1 = new COSDictionary();
        COSName mixedNonDict = new COSName("MixedNonDict");
        arrayWithMixed.add(mixedArrayDict1);
        arrayWithMixed.add(mixedNonDict);
        COSName key4 = new COSName("Key4");
        classMapDictionary.setItem(key4, arrayWithMixed);

        // COSArray of indirect COSDictionaries (Key5)
        COSArray arrayWithIndirectDicts = new COSArray();
        COSDictionary indirectArrayDict1 = new COSDictionary();
        COSDictionary indirectArrayDict2 = new COSDictionary();
        COSObject indirectArrayCosObject1 = new COSObject(indirectArrayDict1);
        COSObject indirectArrayCosObject2 = new COSObject(indirectArrayDict2);
        arrayWithIndirectDicts.add(indirectArrayCosObject1);
        arrayWithIndirectDicts.add(indirectArrayCosObject2);
        COSName key5 = new COSName("Key5");
        classMapDictionary.setItem(key5, arrayWithIndirectDicts);

        // Non-dictionary/non-array entry (Key6) - should be skipped
        COSName key6 = new COSName("Key6");
        COSName nonDictOrArray2 = new COSName("AnotherNonDictOrArray");
        classMapDictionary.setItem(key6, nonDictOrArray2);

        rootDictionary.setItem(COSName.CLASS_MAP, classMapDictionary);

        // Method calls:
        Map<String, Object> result = instance.getClassMap();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(5, result.size()); // Key1, Key2, Key3, Key4, Key5

        // Verify Key1 (Direct COSDictionary)
        Assertions.assertTrue(result.containsKey("Key1"));
        Assertions.assertTrue(result.get("Key1") instanceof PDAttributeObject);

        // Verify Key2 (Indirect COSDictionary)
        Assertions.assertTrue(result.containsKey("Key2"));
        Assertions.assertTrue(result.get("Key2") instanceof PDAttributeObject);

        // Verify Key3 (COSArray of COSDictionaries)
        Assertions.assertTrue(result.containsKey("Key3"));
        Assertions.assertTrue(result.get("Key3") instanceof List);
        List<?> list3 = (List<?>) result.get("Key3");
        Assertions.assertEquals(2, list3.size());
        Assertions.assertTrue(list3.get(0) instanceof PDAttributeObject);
        Assertions.assertTrue(list3.get(1) instanceof PDAttributeObject);

        // Verify Key4 (COSArray of mixed types)
        Assertions.assertTrue(result.containsKey("Key4"));
        Assertions.assertTrue(result.get("Key4") instanceof List);
        List<?> list4 = (List<?>) result.get("Key4");
        Assertions.assertEquals(1, list4.size()); // Only the dictionary should be converted
        Assertions.assertTrue(list4.get(0) instanceof PDAttributeObject);

        // Verify Key5 (COSArray of indirect COSDictionaries)
        Assertions.assertTrue(result.containsKey("Key5"));
        Assertions.assertTrue(result.get("Key5") instanceof List);
        List<?> list5 = (List<?>) result.get("Key5");
        Assertions.assertEquals(2, list5.size());
        Assertions.assertTrue(list5.get(0) instanceof PDAttributeObject);
        Assertions.assertTrue(list5.get(1) instanceof PDAttributeObject);

        // Verify Key6 (Non-dictionary/non-array entry) is skipped
        Assertions.assertFalse(result.containsKey("Key6"));
    }
}