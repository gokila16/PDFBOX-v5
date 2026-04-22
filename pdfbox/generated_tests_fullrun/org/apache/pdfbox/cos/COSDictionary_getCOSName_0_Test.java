package org.apache.pdfbox.cos;

import org.junit.jupiter.api.*;

public class COSDictionary_getCOSName_0_Test
{
    // Assuming COSDictionary, COSName, and COSString are available in the same package or imported.
    // For compilation purposes, we might need minimal definitions if they are not on the classpath,
    // but the hard rules state "Do NOT recreate or redefine any production class."
    // So, we assume they are available.

    @Test
    void getCOSName_keyExistsAndValueIsCOSName() throws Exception
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        COSName expectedName = COSName.AS;
        dict.setItem(COSName.TYPE, expectedName);

        // Method calls:
        COSName result = dict.getCOSName(COSName.TYPE);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertSame(expectedName, result);
    }

    @Test
    void getCOSName_keyDoesNotExist() throws Exception
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        // Dictionary is empty, or does not contain COSName.AS

        // Method calls:
        COSName result = dict.getCOSName(COSName.AS);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertNull(result);
    }

    @Test
    void getCOSName_keyExistsButValueIsNotCOSName() throws Exception
    {
        // Setup:
        COSDictionary dict = new COSDictionary();
        COSString nonNameValue = new COSString("some string value");
        dict.setItem(COSName.TYPE, nonNameValue);

        // Method calls:
        COSName result = dict.getCOSName(COSName.TYPE);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertNull(result);
    }

    @Test
    void getCOSName_nullKey() throws Exception
    {
        // Setup:
        COSDictionary dict = new COSDictionary();

        // Method calls:
        COSName result = dict.getCOSName((COSName) null);

        // Assertions:
        org.junit.jupiter.api.Assertions.assertNull(result);
    }
}