package org.apache.pdfbox.pdmodel.font.encoding;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.font.encoding.StandardEncoding;

public class DictionaryEncoding_getEncodingName_Test {

    @Test
    void getEncodingName_baseEncodingIsNull() throws Exception {
        // Scenario: The baseEncoding field is null, so the method should return "differences".
        // Covers branches: Branch 1
        // Setup:
        COSDictionary fontDictionary = new COSDictionary();
        // The DictionaryEncoding constructor will attempt to retrieve COSName.BASE_ENCODING from fontDictionary.
        // Since fontDictionary is empty, getCOSObject will return null, making baseEncoding null.
        DictionaryEncoding instance = new DictionaryEncoding(fontDictionary);
        // Method calls:
        String actualEncodingName = instance.getEncodingName();
        // Assertions:
        assertEquals("differences", actualEncodingName);
    }

    @Test
    void getEncodingName_baseEncodingIsNotNull() throws Exception {
        // Scenario: The baseEncoding field is a StandardEncoding instance, so the method should return its name concatenated with " with differences".
        // Covers branches: Branch 1 (false path)
        // Setup:
        COSDictionary fontDictionary = new COSDictionary();
        // StandardEncoding has a private constructor; use its static getInstance() method.
        // The COSDictionary expects a COSName for the base encoding, not the PDEncoding object itself.
        fontDictionary.setItem(COSName.BASE_ENCODING, COSName.STANDARD_ENCODING);
        DictionaryEncoding instance = new DictionaryEncoding(fontDictionary);
        // Method calls:
        String actualEncodingName = instance.getEncodingName();
        // Assertions:
        assertEquals("StandardEncoding with differences", actualEncodingName);
    }
}