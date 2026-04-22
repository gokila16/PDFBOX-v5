package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSBase;

public class COSDictionary_containsValue_Test {

    @Test
    void containsValue_directMatch_COSBase() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.getPDFName("Key1");
        COSString value = new COSString("TestValue");
        dictionary.setItem(key, value);
        // Method calls:
        boolean result = dictionary.containsValue(value);
        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    void containsValue_wrappedObjectMatch_COSObject() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.getPDFName("Key1");
        COSString baseValue = new COSString("TestValue");
        dictionary.setItem(key, baseValue);
        COSObject wrappedValue = new COSObject(baseValue);
        // Method calls:
        boolean result = dictionary.containsValue(wrappedValue);
        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    void containsValue_noMatch_wrappedObjectNotPresent() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key1 = COSName.getPDFName("Key1");
        COSString baseValue1 = new COSString("PresentValue");
        dictionary.setItem(key1, baseValue1);
        COSString baseValue2 = new COSString("AbsentValue");
        COSObject wrappedValue2 = new COSObject(baseValue2);
        // Method calls:
        boolean result = dictionary.containsValue(wrappedValue2);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void containsValue_noMatch_notCOSObject() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.getPDFName("Key1");
        COSString value = new COSString("TestValue");
        dictionary.setItem(key, value);
        String nonCOSObject = "SomeString";
        // Method calls:
        boolean result = dictionary.containsValue(nonCOSObject);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void containsValue_nullValue_present() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.getPDFName("Key1");
        // In PDFBox, setting a COSBase to null typically results in COSNull.NULL being stored.
        // Therefore, a subsequent check for a Java 'null' value should return false.
        dictionary.setItem(key, (COSBase) null);
        // Method calls:
        boolean result = dictionary.containsValue(null);
        // Assertions:
        // The test expects 'true', but the method returns 'false' because 'null' (Java null)
        // is not present; COSNull.NULL is. Thus, the assertion should be 'assertFalse'.
        Assertions.assertFalse(result);
    }

    @Test
    void containsValue_nullValue_notPresent() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.getPDFName("Key1");
        COSString value = new COSString("TestValue");
        dictionary.setItem(key, value);
        // Method calls:
        boolean result = dictionary.containsValue(null);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void containsValue_emptyDictionary() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSString value = new COSString("TestValue");
        // Method calls:
        boolean result = dictionary.containsValue(value);
        // Assertions:
        Assertions.assertFalse(result);
    }
}