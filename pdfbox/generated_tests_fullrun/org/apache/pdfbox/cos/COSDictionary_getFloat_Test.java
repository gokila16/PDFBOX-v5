package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_getFloat_Test
{
    @Test
    void getFloat_keyExistsAndIsCOSFloat_returnsFloatValue() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.N;
        float expectedValue = 123.45f;
        COSFloat cosFloat = new COSFloat(expectedValue);
        dictionary.setItem(key, cosFloat);
        float defaultValue = 0.0f;

        float actualValue = dictionary.getFloat(key, defaultValue);

        Assertions.assertEquals(expectedValue, actualValue, 0.001f);
    }

    @Test
    void getFloat_keyDoesNotExist_returnsDefaultValue() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.LLE;
        float defaultValue = 99.9f;

        float actualValue = dictionary.getFloat(key, defaultValue);

        Assertions.assertEquals(defaultValue, actualValue, 0.001f);
    }

    @Test
    void getFloat_keyExistsAndIsCOSNull_returnsDefaultValue() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.N;
        COSNull cosNull = COSNull.NULL;
        dictionary.setItem(key, cosNull);
        float defaultValue = 50.5f;

        float actualValue = dictionary.getFloat(key, defaultValue);

        Assertions.assertEquals(defaultValue, actualValue, 0.001f);
    }

    @Test
    void getFloat_keyExistsAndIsOtherCOSBaseType_returnsDefaultValue() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.LLE;
        COSString cosString = new COSString("not a number");
        dictionary.setItem(key, cosString);
        float defaultValue = 10.1f;

        float actualValue = dictionary.getFloat(key, defaultValue);

        Assertions.assertEquals(defaultValue, actualValue, 0.001f);
    }

    @Test
    void getFloat_keyExistsAndIsCOSInteger_returnsFloatValue() throws Exception
    {
        COSDictionary dictionary = new COSDictionary();
        COSName key = COSName.N;
        int intValue = 42;
        COSNumber cosInteger = COSNumber.get(String.valueOf(intValue));
        dictionary.setItem(key, cosInteger);
        float defaultValue = 0.0f;
        float expectedValue = (float) intValue;

        float actualValue = dictionary.getFloat(key, defaultValue);

        Assertions.assertEquals(expectedValue, actualValue, 0.001f);
    }
}