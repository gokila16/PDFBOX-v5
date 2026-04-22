package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.util.Vector;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType0Font_getDisplacementTest {

    @Test
    public void getDisplacementWhenVertical() throws IOException {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        fontDict.setInt(COSName.WMODE, 1);
        COSArray descendantFontsArray = new COSArray();
        COSDictionary descendantFontDict = new COSDictionary();
        COSDictionary fontDescriptorDict = new COSDictionary();
        fontDescriptorDict.setFloat(COSName.DESCENT, 500);
        descendantFontDict.setItem(COSName.FONT_DESCRIPTOR, fontDescriptorDict);
        COSArray fontMatrixArray = new COSArray();
        fontMatrixArray.add(new COSFloat(1));
        fontMatrixArray.add(new COSFloat(0));
        fontMatrixArray.add(new COSFloat(0));
        fontMatrixArray.add(new COSFloat(1));
        fontMatrixArray.add(new COSFloat(0));
        fontMatrixArray.add(new COSFloat(0));
        descendantFontDict.setItem(COSName.FONT_MATRIX, fontMatrixArray);
        descendantFontsArray.add(descendantFontDict);
        fontDict.setItem(COSName.DESCENDANT_FONTS, descendantFontsArray);
        PDType0Font instance = new PDType0Font(fontDict);
        int code = 0;

        // Method calls:
        Vector resultVector = instance.getDisplacement(code);

        // Assertions:
        Assertions.assertEquals(new Vector(0, 0.5f), resultVector);
    }

    @Test
    public void getDisplacementWhenHorizontal() throws IOException {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        fontDict.setInt(COSName.WMODE, 0);
        COSArray descendantFontsArray = new COSArray();
        COSDictionary descendantFontDict = new COSDictionary();
        COSArray widthsArray = new COSArray();
        widthsArray.add(new COSFloat(200));
        descendantFontDict.setItem(COSName.WIDTHS, widthsArray);
        descendantFontsArray.add(descendantFontDict);
        fontDict.setItem(COSName.DESCENDANT_FONTS, descendantFontsArray);
        PDType0Font instance = new PDType0Font(fontDict);
        int code = 0;

        // Method calls:
        Vector resultVector = instance.getDisplacement(code);

        // Assertions:
        Assertions.assertEquals(new Vector(0.2f, 0), resultVector);
    }
}