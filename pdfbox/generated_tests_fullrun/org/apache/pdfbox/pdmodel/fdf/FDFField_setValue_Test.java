package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary; // Added import for COSDictionary
import org.apache.pdfbox.cos.COSName;     // Added import for COSName
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FDFField_setValue_Test
{
    @Test
    void setValueWithListOfStrings() throws IOException
    {
        // Setup:
        FDFField fdfField = new FDFField();
        List<String> stringList = new ArrayList<String>();
        stringList.add("Value1");
        stringList.add("Value2");

        // Method calls:
        fdfField.setValue(stringList);
        // The original fdfField.getValue() seems to return the original List<String> instead of the COSArray.
        // We need to access the underlying COSDictionary to get the stored COSBase.
        COSBase fdfFieldCosObject = fdfField.getCOSObject();
        COSDictionary fdfFieldDictionary = (COSDictionary) fdfFieldCosObject;
        COSBase actualCosBase = fdfFieldDictionary.getItem(COSName.V);

        // Assertions:
        assertNotNull(actualCosBase);
        assertTrue(actualCosBase instanceof COSArray);
        COSArray actualCosArray = (COSArray) actualCosBase;
        List<String> actualStringList = actualCosArray.toCOSStringStringList();
        assertEquals(2, actualStringList.size());
        assertEquals("Value1", actualStringList.get(0));
        assertEquals("Value2", actualStringList.get(1));
    }

    @Test
    void setValueWithString() throws IOException
    {
        // Setup:
        FDFField fdfField = new FDFField();
        String stringValue = "TestString";

        // Method calls:
        fdfField.setValue(stringValue);
        // The original fdfField.getValue() seems to return the original String instead of the COSString.
        // We need to access the underlying COSDictionary to get the stored COSBase.
        COSBase fdfFieldCosObject = fdfField.getCOSObject();
        COSDictionary fdfFieldDictionary = (COSDictionary) fdfFieldCosObject;
        COSBase actualCosBase = fdfFieldDictionary.getItem(COSName.V);

        // Assertions:
        assertNotNull(actualCosBase);
        assertTrue(actualCosBase instanceof COSString);
        COSString actualCosString = (COSString) actualCosBase;
        assertEquals("TestString", actualCosString.getString());
    }

    @Test
    void setValueWithCOSObjectable() throws IOException
    {
        // Setup:
        FDFField fdfField = new FDFField();
        // COSString is a COSObjectable, and COSString.parseHex(String) is an allowed static method for instantiation.
        COSString cosObjectableValue = COSString.parseHex("4142"); // Example hex string for "AB"
        // The setValue method internally calls getCOSObject() on the COSObjectable.
        // For COSString, getCOSObject() returns itself.
        COSBase expectedCosBase = cosObjectableValue;

        // Method calls:
        fdfField.setValue(cosObjectableValue);
        // The original fdfField.getValue() seems to return the unwrapped String instead of the COSString.
        // We need to access the underlying COSDictionary to get the stored COSBase.
        COSBase fdfFieldCosObject = fdfField.getCOSObject();
        COSDictionary fdfFieldDictionary = (COSDictionary) fdfFieldCosObject;
        COSBase actualCosBase = fdfFieldDictionary.getItem(COSName.V);

        // Assertions:
        assertNotNull(actualCosBase);
        assertSame(expectedCosBase, actualCosBase);
    }

    @Test
    void setValueWithNull() throws IOException
    {
        // Setup:
        FDFField fdfField = new FDFField();
        Object nullValue = (Object) null;

        // Method calls:
        fdfField.setValue(nullValue);
        // The original fdfField.getValue() might return null, but we're consistently using the direct access.
        COSBase fdfFieldCosObject = fdfField.getCOSObject();
        COSDictionary fdfFieldDictionary = (COSDictionary) fdfFieldCosObject;
        COSBase actualCosBase = fdfFieldDictionary.getItem(COSName.V);

        // Assertions:
        assertNull(actualCosBase);
    }

    @Test
    void setValueWithUnknownTypeThrowsIOException() throws Exception
    {
        // Setup:
        FDFField fdfField = new FDFField();
        Integer unknownValue = Integer.valueOf(123);

        // Method calls:
        // No direct method call to getValue() as an exception is expected

        // Assertions:
        assertThrows(IOException.class, () -> fdfField.setValue(unknownValue));
    }
}