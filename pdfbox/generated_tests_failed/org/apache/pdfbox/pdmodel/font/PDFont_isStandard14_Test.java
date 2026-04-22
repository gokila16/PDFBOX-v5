package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream; // Added import for COSStream

public class PDFont_isStandard14_Test
{
    @Test
    void isStandard14_embeddedFontReturnsFalse() throws Exception
    {
        // Setup:
        COSDictionary embeddedDict = new COSDictionary();
        // To correctly simulate an embedded font, the FontDescriptor dictionary
        // must contain a FontFile entry.
        COSDictionary fontDescriptorDict = new COSDictionary();
        fontDescriptorDict.setItem(COSName.FONT_FILE, new COSStream()); // Presence of FontFile implies embedded
        embeddedDict.setItem(COSName.FONT_DESCRIPTOR, fontDescriptorDict);
        embeddedDict.setName(COSName.BASE_FONT, "Helvetica"); // Set a name, though it should be ignored
        PDFont font = new PDType1Font(embeddedDict); // Use PDType1Font as a concrete subclass

        // Method calls:
        boolean result = font.isStandard14();

        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void isStandard14_nonEmbeddedStandard14FontReturnsTrue() throws Exception
    {
        // Setup:
        COSDictionary standard14Dict = new COSDictionary();
        standard14Dict.setName(COSName.BASE_FONT, "Helvetica"); // A known Standard 14 font name
        PDFont font = new PDType1Font(standard14Dict); // Use PDType1Font as a concrete subclass

        // Method calls:
        boolean result = font.isStandard14();

        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    void isStandard14_nonEmbeddedNonStandard14FontReturnsFalse() throws Exception
    {
        // Setup:
        COSDictionary nonStandardDict = new COSDictionary();
        nonStandardDict.setName(COSName.BASE_FONT, "MyCustomFont"); // A known non-Standard 14 font name
        PDFont font = new PDType1Font(nonStandardDict); // Use PDType1Font as a concrete subclass

        // Method calls:
        boolean result = font.isStandard14();

        // Assertions:
        Assertions.assertFalse(result);
    }
}