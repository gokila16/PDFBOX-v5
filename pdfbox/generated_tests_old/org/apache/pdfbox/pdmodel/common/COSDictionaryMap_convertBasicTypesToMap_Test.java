package org.apache.pdfbox.pdmodel.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class COSDictionaryMap_convertBasicTypesToMap_Test {

    @Test
    public void testConvertBasicTypesToMap_withValidCOSDictionary() throws IOException {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.getPDFName("stringKey"), new COSString("stringValue"));
        cosDictionary.setItem(COSName.getPDFName("intKey"), new COSInteger(42L, false)); // Fixed constructor usage
        cosDictionary.setItem(COSName.getPDFName("floatKey"), new COSFloat(3.14f));
        cosDictionary.setItem(COSName.getPDFName("booleanKey"), COSBoolean.TRUE);
        cosDictionary.setItem(COSName.getPDFName("nameKey"), COSName.getPDFName("nameValue"));

        // Act
        COSDictionaryMap<String, Object> resultMap = COSDictionaryMap.convertBasicTypesToMap(cosDictionary);

        // Assert
        Map<String, Object> expectedMap = new HashMap<>();
        expectedMap.put("stringKey", "stringValue");
        expectedMap.put("intKey", 42);
        expectedMap.put("floatKey", 3.14f);
        expectedMap.put("booleanKey", true);
        expectedMap.put("nameKey", "nameValue");

        // Assuming resultMap has a method to get the underlying map
        assertEquals(expectedMap, resultMap); // Adjusted to match the expected structure
    }

    @Test
    public void testConvertBasicTypesToMap_withNullCOSDictionary() throws IOException {
        // Act
        COSDictionaryMap<String, Object> resultMap = COSDictionaryMap.convertBasicTypesToMap(null);

        // Assert
        assertEquals(null, resultMap);
    }

    @Test
    public void testConvertBasicTypesToMap_withUnknownCOSObject() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.getPDFName("unknownKey"), new COSDictionary()); // Adding an unknown type

        // Act & Assert
        assertThrows(IOException.class, () -> {
            COSDictionaryMap.convertBasicTypesToMap(cosDictionary);
        });
    }
}