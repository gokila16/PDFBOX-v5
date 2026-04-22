package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.font.encoding.DictionaryEncoding;
import org.apache.pdfbox.pdmodel.font.encoding.Encoding;
import org.apache.pdfbox.pdmodel.font.encoding.MacRomanEncoding;
import org.apache.pdfbox.pdmodel.font.encoding.StandardEncoding;

import java.io.IOException;

public class PDSimpleFont_isStandard14_Test {

    @Test
    void isStandard14_encodingIsNotDictionaryEncoding_returnsFalse() throws IOException {
        // Setup:
        PDSimpleFont instance = PDType1Font.HELVETICA;
        Encoding nonDictionaryEncoding = MacRomanEncoding.INSTANCE;
        instance.setEncoding(nonDictionaryEncoding);

        // Method calls:
        boolean result = instance.isStandard14();

        // Assertions:
        Assertions.assertEquals(false, result);
    }

    @Test
    void isStandard14_encodingIsDictionaryEncodingWithEmptyDifferences_returnsFalse() throws IOException {
        // Setup:
        PDSimpleFont instance = PDType1Font.HELVETICA;
        Encoding baseEncoding = StandardEncoding.INSTANCE;
        DictionaryEncoding dictionaryEncoding = new DictionaryEncoding(baseEncoding); // This constructor creates an empty differences map
        instance.setEncoding(dictionaryEncoding);

        // Method calls:
        boolean result = instance.isStandard14();

        // Assertions:
        Assertions.assertEquals(false, result);
    }

    @Test
    void isStandard14_encodingIsDictionaryEncodingWithMatchingDifferences_returnsFalse() throws IOException {
        // Setup:
        PDSimpleFont instance = PDType1Font.HELVETICA;
        COSDictionary cosDictionary = new COSDictionary();
        // Assuming StandardEncoding maps 32 to "space"
        cosDictionary.setItem(COSName.getPDFName("32"), COSName.getPDFName("space"));
        DictionaryEncoding dictionaryEncoding = new DictionaryEncoding(COSName.STANDARD_ENCODING, cosDictionary);
        instance.setEncoding(dictionaryEncoding);

        // Method calls:
        boolean result = instance.isStandard14();

        // Assertions:
        Assertions.assertEquals(false, result);
    }

    @Test
    void isStandard14_encodingIsDictionaryEncodingWithNonMatchingDifferences_returnsFalse() throws IOException {
        // Setup:
        PDSimpleFont instance = PDType1Font.HELVETICA;
        COSDictionary cosDictionary = new COSDictionary();
        // Assuming StandardEncoding maps 32 to "space", so "nonExistentGlyph" will not match
        cosDictionary.setItem(COSName.getPDFName("32"), COSName.getPDFName("nonExistentGlyph"));
        DictionaryEncoding dictionaryEncoding = new DictionaryEncoding(COSName.STANDARD_ENCODING, cosDictionary);
        instance.setEncoding(dictionaryEncoding);

        // Method calls:
        boolean result = instance.isStandard14();

        // Assertions:
        Assertions.assertEquals(false, result);
    }
}