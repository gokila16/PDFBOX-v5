package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.PDDocument;

public class COSDictionary_getLong_Test
{
    @Test
    public void getLong_keyExistsAndIsCOSNumber_returnsLongValue() throws IOException
    {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDocument cosDocument = pdDocument.getDocument();
        COSDictionary dictionary = cosDocument.getCOSObject();
        COSName key = new COSName("TestKey"); // Replaced COSName.get with new COSName
        COSNumber number = COSNumber.get("123");
        long defaultValue = 999L;
        dictionary.setItem(key, (COSBase) number);

        // Method calls:
        long result = dictionary.getLong(key, defaultValue);
        pdDocument.close(); // Close document to prevent resource leaks

        // Assertions:
        Assertions.assertEquals(123L, result);
    }

    @Test
    public void getLong_keyExistsAndIsCOSNumber_negativeValue_returnsLongValue() throws IOException
    {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDocument cosDocument = pdDocument.getDocument();
        COSDictionary dictionary = cosDocument.getCOSObject();
        COSName key = new COSName("NegativeKey"); // Replaced COSName.get with new COSName
        COSNumber number = COSNumber.get("-456");
        long defaultValue = 999L;
        dictionary.setItem(key, (COSBase) number);

        // Method calls:
        long result = dictionary.getLong(key, defaultValue);
        pdDocument.close(); // Close document to prevent resource leaks

        // Assertions:
        Assertions.assertEquals(-456L, result);
    }

    @Test
    public void getLong_keyExistsAndIsCOSNumber_zeroValue_returnsZero() throws IOException
    {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDocument cosDocument = pdDocument.getDocument();
        COSDictionary dictionary = cosDocument.getCOSObject();
        COSName key = new COSName("ZeroKey"); // Replaced COSName.get with new COSName
        COSNumber number = COSNumber.get("0");
        long defaultValue = 999L;
        dictionary.setItem(key, (COSBase) number);

        // Method calls:
        long result = dictionary.getLong(key, defaultValue);
        pdDocument.close(); // Close document to prevent resource leaks

        // Assertions:
        Assertions.assertEquals(0L, result);
    }

    @Test
    public void getLong_keyExistsAndIsCOSNumber_largeValue_returnsLargeValue() throws IOException
    {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDocument cosDocument = pdDocument.getDocument();
        COSDictionary dictionary = cosDocument.getCOSObject();
        COSName key = new COSName("LargeKey"); // Replaced COSName.get with new COSName
        COSNumber number = COSNumber.get("9223372036854775807"); // Long.MAX_VALUE
        long defaultValue = 999L;
        dictionary.setItem(key, (COSBase) number);

        // Method calls:
        long result = dictionary.getLong(key, defaultValue);
        pdDocument.close(); // Close document to prevent resource leaks

        // Assertions:
        Assertions.assertEquals(9223372036854775807L, result);
    }

    @Test
    public void getLong_keyExistsAndIsCOSNumber_smallValue_returnsSmallValue() throws IOException
    {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDocument cosDocument = pdDocument.getDocument();
        COSDictionary dictionary = cosDocument.getCOSObject();
        COSName key = new COSName("SmallKey"); // Replaced COSName.get with new COSName
        COSNumber number = COSNumber.get("-9223372036854775808"); // Long.MIN_VALUE
        long defaultValue = 999L;
        dictionary.setItem(key, (COSBase) number);

        // Method calls:
        long result = dictionary.getLong(key, defaultValue);
        pdDocument.close(); // Close document to prevent resource leaks

        // Assertions:
        Assertions.assertEquals(-9223372036854775808L, result);
    }

    @Test
    public void getLong_keyNotPresent_returnsDefaultValue() throws IOException
    {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDocument cosDocument = pdDocument.getDocument();
        COSDictionary dictionary = cosDocument.getCOSObject();
        COSName key = new COSName("NonExistentKey"); // Replaced COSName.get with new COSName
        long defaultValue = 999L;

        // Method calls:
        long result = dictionary.getLong(key, defaultValue);
        pdDocument.close(); // Close document to prevent resource leaks

        // Assertions:
        Assertions.assertEquals(999L, result);
    }

    @Test
    public void getLong_keyExistsButValueIsNull_returnsDefaultValue() throws IOException
    {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDocument cosDocument = pdDocument.getDocument();
        COSDictionary dictionary = cosDocument.getCOSObject();
        COSName key = new COSName("NullValueKey"); // Replaced COSName.get with new COSName
        COSNull cosNull = COSNull.NULL;
        long defaultValue = 777L;
        dictionary.setItem(key, (COSBase) cosNull);

        // Method calls:
        long result = dictionary.getLong(key, defaultValue);
        pdDocument.close(); // Close document to prevent resource leaks

        // Assertions:
        Assertions.assertEquals(777L, result);
    }

    @Test
    public void getLong_keyExistsButValueIsCOSString_returnsDefaultValue() throws IOException
    {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDocument cosDocument = pdDocument.getDocument();
        COSDictionary dictionary = cosDocument.getCOSObject();
        COSName key = new COSName("StringValueKey"); // Replaced COSName.get with new COSName
        COSString cosString = new COSString("not a number");
        long defaultValue = 111L;
        dictionary.setItem(key, (COSBase) cosString);

        // Method calls:
        long result = dictionary.getLong(key, defaultValue);
        pdDocument.close(); // Close document to prevent resource leaks

        // Assertions:
        Assertions.assertEquals(111L, result);
    }

    @Test
    public void getLong_keyExistsButValueIsCOSArray_returnsDefaultValue() throws IOException
    {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDocument cosDocument = pdDocument.getDocument();
        COSDictionary dictionary = cosDocument.getCOSObject();
        COSName key = new COSName("ArrayValueKey"); // Replaced COSName.get with new COSName
        COSArray cosArray = new COSArray();
        long defaultValue = 222L;
        dictionary.setItem(key, (COSBase) cosArray);

        // Method calls:
        long result = dictionary.getLong(key, defaultValue);
        pdDocument.close(); // Close document to prevent resource leaks

        // Assertions:
        Assertions.assertEquals(222L, result);
    }

    @Test
    public void getLong_keyExistsButValueIsCOSDictionary_returnsDefaultValue() throws IOException
    {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDocument cosDocument = pdDocument.getDocument();
        COSDictionary dictionary = cosDocument.getCOSObject();
        COSName key = new COSName("DictValueKey"); // Replaced COSName.get with new COSName
        PDDocument innerPdDocument = new PDDocument(); // Create a separate document for the inner dictionary
        COSDocument innerCosDocument = innerPdDocument.getDocument();
        COSDictionary innerDictionary = innerCosDocument.getCOSObject();
        long defaultValue = 333L;
        dictionary.setItem(key, (COSBase) innerDictionary);

        // Method calls:
        long result = dictionary.getLong(key, defaultValue);
        pdDocument.close(); // Close outer document
        innerPdDocument.close(); // Close inner document to prevent resource leaks

        // Assertions:
        Assertions.assertEquals(333L, result);
    }
}