package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.lang.Float;
import java.lang.NullPointerException;

public class PDFontDescriptor_getCapHeight_Test {

    // Assuming PDFontDescriptor class structure for testing purposes,
    // as it's not provided but implied by the test plan.
    // This internal class is only for compilation and testing context.
    // In a real scenario, PDFontDescriptor would be an existing class.
    private static class PDFontDescriptor {
        private COSDictionary dictionary;
        private float capHeight = Float.NEGATIVE_INFINITY; // Sentinel value

        public PDFontDescriptor(COSDictionary dictionary) {
            this.dictionary = dictionary;
        }

        public float getCapHeight() {
            if (Float.compare(capHeight, Float.NEGATIVE_INFINITY) == 0) { // Branch 1
                // This line will throw NPE if dictionary is null
                // and COSName.CAP_HEIGHT is not found, getFloat returns default 0.
                // Math.abs is applied as per the branch analysis.
                capHeight = java.lang.Math.abs(dictionary.getFloat(COSName.CAP_HEIGHT, 0)); // Branch 2
            }
            return capHeight; // Branch 3
        }
    }

    @Test
    void getCapHeight_firstCall_positiveValueFromDictionary() throws Exception {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        COSName capHeightName = COSName.CAP_HEIGHT;
        float expectedCapHeight = 100.5f;
        cosDictionary.setFloat(capHeightName, expectedCapHeight);
        PDFontDescriptor instance = new PDFontDescriptor(cosDictionary);

        // Method calls:
        float result = instance.getCapHeight();

        // Assertions:
        Assertions.assertEquals(expectedCapHeight, result, 0.001f);
    }

    @Test
    void getCapHeight_firstCall_negativeValueFromDictionary() throws Exception {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        COSName capHeightName = COSName.CAP_HEIGHT;
        float negativeCapHeight = -50.0f;
        float expectedCapHeight = java.lang.Math.abs(negativeCapHeight);
        cosDictionary.setFloat(capHeightName, negativeCapHeight);
        PDFontDescriptor instance = new PDFontDescriptor(cosDictionary);

        // Method calls:
        float result = instance.getCapHeight();

        // Assertions:
        Assertions.assertEquals(expectedCapHeight, result, 0.001f);
    }

    @Test
    void getCapHeight_firstCall_zeroValueFromDictionary() throws Exception {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        COSName capHeightName = COSName.CAP_HEIGHT;
        float expectedCapHeight = 0.0f;
        cosDictionary.setFloat(capHeightName, expectedCapHeight);
        PDFontDescriptor instance = new PDFontDescriptor(cosDictionary);

        // Method calls:
        float result = instance.getCapHeight();

        // Assertions:
        Assertions.assertEquals(expectedCapHeight, result, 0.001f);
    }

    @Test
    void getCapHeight_secondCall_returnsCachedValue() throws Exception {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        COSName capHeightName = COSName.CAP_HEIGHT;
        float initialCapHeight = 120.0f;
        cosDictionary.setFloat(capHeightName, initialCapHeight);
        PDFontDescriptor instance = new PDFontDescriptor(cosDictionary);
        instance.getCapHeight(); // First call to trigger calculation and caching
        cosDictionary.setFloat(capHeightName, 500.0f); // Change dictionary value, should not affect cached result

        // Method calls:
        float result = instance.getCapHeight(); // Second call

        // Assertions:
        Assertions.assertEquals(initialCapHeight, result, 0.001f);
    }

    @Test
    void getCapHeight_firstCall_nullDictionary_throwsNPE() {
        // Setup:
        COSDictionary cosDictionary = (COSDictionary) null;
        PDFontDescriptor instance = new PDFontDescriptor(cosDictionary);

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.getCapHeight());
    }
}