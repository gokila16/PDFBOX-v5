package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import java.lang.NullPointerException;

class PDFontDescriptor_getXHeight_Test {

    @Test
    void getXHeightThrowsNPEWhenDicIsNullAndXHeightIsUninitialized() throws Exception {
        // Setup: PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);
        // The constructor for PDFontDescriptor that takes a COSDictionary is PDFontDescriptor(COSDictionary dictionary)
        // To pass null for the dictionary, we need to cast null to COSDictionary.
        // However, the plan specifies `/* COSDictionary */null`, which implies the type.
        // The actual constructor is `PDFontDescriptor(COSDictionary dictionary)`.
        // So, `new PDFontDescriptor((COSDictionary)null)` is the correct interpretation.
        PDFontDescriptor instance = new PDFontDescriptor((org.apache.pdfbox.cos.COSDictionary)null);

        // Assertions: assertThrows(NullPointerException.class, () -> instance.getXHeight());
        Assertions.assertThrows(NullPointerException.class, () -> instance.getXHeight());
    }

    @Test
    void getXHeightReturnsDefaultValueWhenXHeightIsNotSentinel() throws Exception {
        // Setup: PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);
        // Assumption: The 'xHeight' field in PDFontDescriptor defaults to 0.0f (the default for a float primitive)
        // if not explicitly initialized to Float.NEGATIVE_INFINITY in the class definition.
        // The previous setup with a null COSDictionary caused a NullPointerException when getXHeight() tried to access 'dic'.
        // To test the default value (0.0f) when XHeight is not explicitly defined in the dictionary,
        // we must provide a non-null, but empty, COSDictionary.
        COSDictionary dictionary = new COSDictionary();
        PDFontDescriptor instance = new PDFontDescriptor(dictionary);

        // Method calls: float result = instance.getXHeight();
        float result = instance.getXHeight();

        // Assertions: assertEquals(0.0f, result, 0.0f);
        Assertions.assertEquals(0.0f, result, 0.0f);
    }
}