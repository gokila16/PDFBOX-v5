package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
// import org.apache.pdfbox.cos.COSBase; // Already in package
// import org.apache.pdfbox.cos.COSDictionary; // Already in package
// import org.apache.pdfbox.cos.COSName; // Already in package
// import org.apache.pdfbox.cos.COSString; // Already in package
// import org.apache.pdfbox.cos.COSNull; // Already in package

public class COSDictionary_getDictionaryObject_Test
{
    @Test
    public void shouldReturnFirstKeyValueWhenPresent() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName firstKey = new COSName("Key1");
        COSName secondKey = new COSName("Key2");
        COSString expectedValue = new COSString("Value1");
        dictionary.put(firstKey, expectedValue);
        dictionary.put(secondKey, new COSString("Value2")); // Ensure secondKey also has a value
        // Method calls:
        COSBase result = dictionary.getDictionaryObject(firstKey, secondKey);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertSame(expectedValue, result);
    }

    @Test
    public void shouldReturnSecondKeyValueWhenFirstKeyNotPresent() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName firstKey = new COSName("Key1");
        COSName secondKey = new COSName("Key2");
        COSString expectedValue = new COSString("Value2");
        // firstKey is not put, so getDictionaryObject(firstKey) will return null
        dictionary.put(secondKey, expectedValue);
        // Method calls:
        COSBase result = dictionary.getDictionaryObject(firstKey, secondKey);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertSame(expectedValue, result);
    }

    @Test
    public void shouldReturnNullWhenNeitherKeyIsPresent() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName firstKey = new COSName("Key1");
        COSName secondKey = new COSName("Key2");
        // Neither key is put, so both getDictionaryObject(key) calls will return null
        // Method calls:
        COSBase result = dictionary.getDictionaryObject(firstKey, secondKey);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void shouldReturnNullWhenFirstKeyNotPresentAndSecondKeyParameterIsNull() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName firstKey = new COSName("Key1");
        COSName secondKey = null;
        // firstKey is not put, so getDictionaryObject(firstKey) will return null
        // Method calls:
        COSBase result = dictionary.getDictionaryObject(firstKey, secondKey);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void shouldReturnSecondKeyValueWhenFirstKeyIsCOSNull() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName firstKey = new COSName("Key1");
        COSName secondKey = new COSName("Key2");
        COSString expectedValue = new COSString("Value2");
        dictionary.put(firstKey, COSNull.COS_NULL); // getDictionaryObject(firstKey) will return null
        dictionary.put(secondKey, expectedValue);
        // Method calls:
        COSBase result = dictionary.getDictionaryObject(firstKey, secondKey);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertSame(expectedValue, result);
    }

    @Test
    public void shouldReturnNullWhenFirstKeyIsCOSNullAndSecondKeyNotPresent() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName firstKey = new COSName("Key1");
        COSName secondKey = new COSName("Key2");
        dictionary.put(firstKey, COSNull.COS_NULL); // getDictionaryObject(firstKey) will return null
        // secondKey is not put, so getDictionaryObject(secondKey) will return null
        // Method calls:
        COSBase result = dictionary.getDictionaryObject(firstKey, secondKey);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void shouldReturnNullWhenFirstKeyIsCOSNullAndSecondKeyIsCOSNull() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName firstKey = new COSName("Key1");
        COSName secondKey = new COSName("Key2");
        dictionary.put(firstKey, COSNull.COS_NULL); // getDictionaryObject(firstKey) will return null
        dictionary.put(secondKey, COSNull.COS_NULL); // getDictionaryObject(secondKey) will return null
        // Method calls:
        COSBase result = dictionary.getDictionaryObject(firstKey, secondKey);
        // Assertions:
        Assertions.assertNull(result);
    }
}