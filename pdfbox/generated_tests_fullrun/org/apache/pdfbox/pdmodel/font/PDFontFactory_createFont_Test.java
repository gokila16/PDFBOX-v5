package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.apache.pdfbox.pdmodel.font.PDFontFactory;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.PDType1CFont;
import org.apache.pdfbox.pdmodel.font.PDTrueTypeFont;
import org.apache.pdfbox.pdmodel.font.PDType3Font;
import org.apache.pdfbox.pdmodel.font.PDType0Font;

public class PDFontFactory_createFont_Test {

    @Test
    void testCreateFontWithNonFontType() throws IOException {
        // Scenario: Verifies that if the dictionary's Type entry is not 'Font', the method proceeds and returns a default Type1 font.
        // Covers branches: Branch 1 (true), Branch 11 (true)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.TYPE, COSName.SUBTYPE);
        // Method calls:
        PDFont returnedPDFont = PDFontFactory.createFont(dictionary, (ResourceCache) null);
        // Assertions:
        Assertions.assertNotNull(returnedPDFont);
        Assertions.assertTrue(returnedPDFont instanceof PDType1Font);
    }

    @Test
    void testCreateType1Font() throws IOException {
        // Scenario: Verifies that a dictionary with SubType 'Type1' and no FontFile3 in FontDescriptor creates a PDType1Font.
        // Covers branches: Branch 1 (false), Branch 2 (true), Branch 3 (false)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.TYPE, COSName.FONT);
        dictionary.setItem(COSName.SUBTYPE, COSName.TYPE1);
        // Method calls:
        PDFont returnedPDFont = PDFontFactory.createFont(dictionary, (ResourceCache) null);
        // Assertions:
        Assertions.assertNotNull(returnedPDFont);
        Assertions.assertTrue(returnedPDFont instanceof PDType1Font);
    }

    @Test
    void testCreateType1CFontFromType1() throws IOException {
        // Scenario: Verifies that a dictionary with SubType 'Type1' and FontFile3 in FontDescriptor creates a PDType1CFont.
        // Covers branches: Branch 1 (false), Branch 2 (true), Branch 3 (true)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.TYPE, COSName.FONT);
        dictionary.setItem(COSName.SUBTYPE, COSName.TYPE1);
        COSDictionary fontDescriptor = new COSDictionary();
        fontDescriptor.setItem(COSName.FONT_FILE3, COSName.TYPE);
        dictionary.setItem(COSName.FONT_DESC, fontDescriptor);
        // Method calls:
        PDFont returnedPDFont = PDFontFactory.createFont(dictionary, (ResourceCache) null);
        // Assertions:
        Assertions.assertNotNull(returnedPDFont);
        Assertions.assertTrue(returnedPDFont instanceof PDType1CFont);
    }

    @Test
    void testCreateMMType1Font() throws IOException {
        // Scenario: Verifies that a dictionary with SubType 'MMType1' and no FontFile3 in FontDescriptor creates a font instance. Due to import restrictions, specific type assertion is limited to PDFont.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 4 (true), Branch 5 (false)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.TYPE, COSName.FONT);
        dictionary.setItem(COSName.SUBTYPE, COSName.MM_TYPE1);
        // Method calls:
        PDFont returnedPDFont = PDFontFactory.createFont(dictionary, (ResourceCache) null);
        // Assertions:
        Assertions.assertNotNull(returnedPDFont);
        Assertions.assertTrue(returnedPDFont instanceof PDFont);
    }

    @Test
    void testCreateType1CFontFromMMType1() throws IOException {
        // Scenario: Verifies that a dictionary with SubType 'MMType1' and FontFile3 in FontDescriptor creates a PDType1CFont.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 4 (true), Branch 5 (true)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.TYPE, COSName.FONT);
        dictionary.setItem(COSName.SUBTYPE, COSName.MM_TYPE1);
        COSDictionary fontDescriptor = new COSDictionary();
        fontDescriptor.setItem(COSName.FONT_FILE3, COSName.TYPE);
        dictionary.setItem(COSName.FONT_DESC, fontDescriptor);
        // Method calls:
        PDFont returnedPDFont = PDFontFactory.createFont(dictionary, (ResourceCache) null);
        // Assertions:
        Assertions.assertNotNull(returnedPDFont);
        Assertions.assertTrue(returnedPDFont instanceof PDType1CFont);
    }

    @Test
    void testCreateTrueTypeFont() throws IOException {
        // Scenario: Verifies that a dictionary with SubType 'TrueType' creates a PDTrueTypeFont.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 4 (false), Branch 6 (true)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.TYPE, COSName.FONT);
        dictionary.setItem(COSName.SUBTYPE, COSName.TRUE_TYPE);
        // Method calls:
        PDFont returnedPDFont = PDFontFactory.createFont(dictionary, (ResourceCache) null);
        // Assertions:
        Assertions.assertNotNull(returnedPDFont);
        Assertions.assertTrue(returnedPDFont instanceof PDTrueTypeFont);
    }

    @Test
    void testCreateType3Font() throws IOException {
        // Scenario: Verifies that a dictionary with SubType 'Type3' creates a PDType3Font.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 4 (false), Branch 6 (false), Branch 7 (true)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.TYPE, COSName.FONT);
        dictionary.setItem(COSName.SUBTYPE, COSName.TYPE3);
        // Method calls:
        PDFont returnedPDFont = PDFontFactory.createFont(dictionary, (ResourceCache) null);
        // Assertions:
        Assertions.assertNotNull(returnedPDFont);
        Assertions.assertTrue(returnedPDFont instanceof PDType3Font);
    }

    @Test
    void testCreateType0Font() throws IOException {
        // Scenario: Verifies that a dictionary with SubType 'Type0' creates a PDType0Font, assuming helper methods do not trigger internal branches due to construction limitations.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 4 (false), Branch 6 (false), Branch 7 (false), Branch 8 (true)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.TYPE, COSName.FONT);
        dictionary.setItem(COSName.SUBTYPE, COSName.TYPE0);

        // FIX: PDType0Font requires a DescendantFonts array in its dictionary.
        // The original test was missing this, leading to "Missing descendant font array" IOException.
        COSArray descendantFonts = new COSArray();
        COSDictionary descendantFontDict = new COSDictionary();
        descendantFontDict.setItem(COSName.TYPE, COSName.FONT);
        descendantFontDict.setItem(COSName.SUBTYPE, COSName.CID_FONT_TYPE2); // A common CID font subtype for Type0
        descendantFonts.add(descendantFontDict);
        dictionary.setItem(COSName.DESCENDANT_FONTS, descendantFonts);

        // Method calls:
        PDFont returnedPDFont = PDFontFactory.createFont(dictionary, (ResourceCache) null);
        // Assertions:
        Assertions.assertNotNull(returnedPDFont);
        Assertions.assertTrue(returnedPDFont instanceof PDType0Font);
    }

    @Test
    void testCreateFontThrowsIOExceptionForCIDFontType0() throws Exception {
        // Scenario: Verifies that a dictionary with SubType 'CIDFontType0' throws an IOException.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 4 (false), Branch 6 (false), Branch 7 (false), Branch 8 (false), Branch 9 (true)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.TYPE, COSName.FONT);
        dictionary.setItem(COSName.SUBTYPE, COSName.CID_FONT_TYPE0);
        // Method calls:
        // No direct method call, assertion handles execution
        // Assertions:
        Assertions.assertThrows(IOException.class, () -> PDFontFactory.createFont(dictionary, (ResourceCache) null));
    }

    @Test
    void testCreateFontThrowsIOExceptionForCIDFontType2() throws Exception {
        // Scenario: Verifies that a dictionary with SubType 'CIDFontType2' throws an IOException.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 4 (false), Branch 6 (false), Branch 7 (false), Branch 8 (false), Branch 9 (false), Branch 10 (true)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.TYPE, COSName.FONT);
        dictionary.setItem(COSName.SUBTYPE, COSName.CID_FONT_TYPE2);
        // Method calls:
        // No direct method call, assertion handles execution
        // Assertions:
        Assertions.assertThrows(IOException.class, () -> PDFontFactory.createFont(dictionary, (ResourceCache) null));
    }

    @Test
    void testCreateFontWithUnknownSubTypeDefaultsToType1() throws IOException {
        // Scenario: Verifies that a dictionary with an unknown SubType (using an existing COSName constant not matching any known subtypes) defaults to creating a PDType1Font.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 4 (false), Branch 6 (false), Branch 7 (false), Branch 8 (false), Branch 9 (false), Branch 10 (false), Branch 11 (true)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.TYPE, COSName.FONT);
        dictionary.setItem(COSName.SUBTYPE, COSName.TYPE);
        // Method calls:
        PDFont returnedPDFont = PDFontFactory.createFont(dictionary, (ResourceCache) null);
        // Assertions:
        Assertions.assertNotNull(returnedPDFont);
        Assertions.assertTrue(returnedPDFont instanceof PDType1Font);
    }
}