package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSInteger;

public class COSDictionary_getBoolean_Test
{
    @Test
    public void getBoolean_firstKeyIsCOSBooleanTrue_returnsTrue() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName firstKey = new COSName("Key1");
        COSName secondKey = new COSName("Key2");
        boolean defaultValue = false;
        dictionary.setItem(firstKey, COSBoolean.TRUE);

        // Method calls:
        boolean result = dictionary.getBoolean(firstKey, secondKey, defaultValue);

        // Assertions:
        Assertions.assertEquals(true, result);
    }

    @Test
    public void getBoolean_firstKeyIsCOSBooleanFalse_returnsFalse() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName firstKey = new COSName("Key1");
        COSName secondKey = new COSName("Key2");
        boolean defaultValue = true;
        dictionary.setItem(firstKey, COSBoolean.FALSE);

        // Method calls:
        boolean result = dictionary.getBoolean(firstKey, secondKey, defaultValue);

        // Assertions:
        Assertions.assertEquals(false, result);
    }

    @Test
    public void getBoolean_firstKeyIsNull_secondKeyIsCOSBooleanTrue_returnsTrue() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName firstKey = new COSName("Key1");
        COSName secondKey = new COSName("Key2");
        boolean defaultValue = false;
        dictionary.setItem(secondKey, COSBoolean.TRUE);

        // Method calls:
        boolean result = dictionary.getBoolean(firstKey, secondKey, defaultValue);

        // Assertions:
        Assertions.assertEquals(true, result);
    }

    @Test
    public void getBoolean_firstKeyIsNull_secondKeyIsCOSBooleanFalse_returnsFalse() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName firstKey = new COSName("Key1");
        COSName secondKey = new COSName("Key2");
        boolean defaultValue = true;
        dictionary.setItem(secondKey, COSBoolean.FALSE);

        // Method calls:
        boolean result = dictionary.getBoolean(firstKey, secondKey, defaultValue);

        // Assertions:
        Assertions.assertEquals(false, result);
    }

    @Test
    public void getBoolean_keysNotFound_returnsDefaultValue() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName firstKey = new COSName("Key1");
        COSName secondKey = new COSName("Key2");
        boolean defaultValue = true;

        // Method calls:
        boolean result = dictionary.getBoolean(firstKey, secondKey, defaultValue);

        // Assertions:
        Assertions.assertEquals(defaultValue, result);
    }

    @Test
    public void getBoolean_firstKeyIsNonBoolean_returnsDefaultValue() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName firstKey = new COSName("Key1");
        COSName secondKey = new COSName("Key2");
        boolean defaultValue = true;
        dictionary.setItem(firstKey, COSInteger.get(123));

        // Method calls:
        boolean result = dictionary.getBoolean(firstKey, secondKey, defaultValue);

        // Assertions:
        Assertions.assertEquals(defaultValue, result);
    }

    @Test
    public void getBoolean_firstKeyIsNonBoolean_secondKeyIsCOSBoolean_returnsDefaultValue() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName firstKey = new COSName("Key1");
        COSName secondKey = new COSName("Key2");
        boolean defaultValue = true;
        dictionary.setItem(firstKey, COSInteger.get(123));
        dictionary.setItem(secondKey, COSBoolean.FALSE);

        // Method calls:
        boolean result = dictionary.getBoolean(firstKey, secondKey, defaultValue);

        // Assertions:
        Assertions.assertEquals(defaultValue, result);
    }
}