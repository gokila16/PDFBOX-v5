package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.util.Vector;

public class PDType0Font_getDisplacement_Test {

    @Test
    public void getDisplacement_isVerticalTrue_returnsCalculatedVector() throws IOException {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        fontDict.setName(COSName.TYPE, COSName.FONT.getName()); // Added to satisfy PDType0Font constructor requirements
        fontDict.setName(COSName.SUBTYPE, COSName.TYPE0.getName()); // Added to satisfy PDType0Font constructor requirements
        fontDict.setInt(COSName.WMODE, 1); // Configures the font to be vertical, making `isVertical()` return true.
        COSArray descendantFontsArray = new COSArray();
        COSDictionary descendantFontDict = new COSDictionary();
        descendantFontDict.setName(COSName.TYPE, COSName.FONT.getName()); // Added to satisfy PDFontFactory.createDescendantFont
        descendantFontDict.setName(COSName.SUBTYPE, COSName.CID_FONT_TYPE2.getName()); // Added to satisfy PDFontFactory.createDescendantFont
        descendantFontsArray.add(descendantFontDict);
        fontDict.setItem(COSName.DESCENDANT_FONTS, descendantFontsArray);
        PDType0Font instance = new PDType0Font(fontDict);
        int code = 0;
        // Assumption: For a PDCIDFont created from a minimal descendantFontDict, getVerticalDisplacementVectorY(code) returns 0.

        // Method calls:
        Vector result = instance.getDisplacement(code);

        // Assertions:
        Assertions.assertEquals(new Vector(0, 0 / 1000f), result);
    }

    @Test
    public void getDisplacement_isVerticalFalse_returnsSuperDisplacement() throws IOException {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        fontDict.setName(COSName.TYPE, COSName.FONT.getName()); // Added to satisfy PDType0Font constructor requirements
        fontDict.setName(COSName.SUBTYPE, COSName.TYPE0.getName()); // Added to satisfy PDType0Font constructor requirements
        fontDict.setInt(COSName.WMODE, 0); // Configures the font to be horizontal, making `isVertical()` return false.
        // Added descendant fonts array and its required entries to satisfy PDType0Font constructor
        COSArray descendantFontsArray = new COSArray();
        COSDictionary descendantFontDict = new COSDictionary();
        descendantFontDict.setName(COSName.TYPE, COSName.FONT.getName());
        descendantFontDict.setName(COSName.SUBTYPE, COSName.CID_FONT_TYPE2.getName());
        descendantFontsArray.add(descendantFontDict);
        fontDict.setItem(COSName.DESCENDANT_FONTS, descendantFontsArray);
        PDType0Font instance = new PDType0Font(fontDict);
        int code = 0;
        // Assumption: The superclass's `getDisplacement(code)` method returns `new Vector(0, 0)` for a default font.

        // Method calls:
        Vector result = instance.getDisplacement(code);

        // Assertions:
        Assertions.assertEquals(new Vector(0, 0), result);
    }
}