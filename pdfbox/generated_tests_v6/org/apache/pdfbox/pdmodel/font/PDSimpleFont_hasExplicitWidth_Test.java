package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDSimpleFont_hasExplicitWidth_Test {

    @Test
    public void hasExplicitWidthReturnsTrueForValidCode() throws IOException {
        COSDictionary dict = new COSDictionary();
        dict.setInt(COSName.FIRST_CHAR, 0);
        dict.setInt(COSName.WIDTHS, 1); // Assuming this sets a valid width
        PDSimpleFont instance = new PDType1Font(dict, PDType1Font.FontName.HELVETICA);
        boolean result = instance.hasExplicitWidth(0);
        Assertions.assertTrue(result);
    }

    @Test
    public void hasExplicitWidthReturnsFalseForCodeOutOfRange() throws IOException {
        COSDictionary dict = new COSDictionary();
        dict.setInt(COSName.FIRST_CHAR, 5);
        dict.setInt(COSName.WIDTHS, 1); // Assuming this sets a valid width
        PDSimpleFont instance = new PDType1Font(dict, PDType1Font.FontName.HELVETICA);
        boolean result = instance.hasExplicitWidth(4);
        Assertions.assertFalse(result);
    }

    @Test
    public void hasExplicitWidthThrowsIOExceptionOnInvalidDictionary() throws Exception {
        COSDictionary dict = new COSDictionary(); // No valid FIRST_CHAR or WIDTHS set
        PDSimpleFont instance = new PDType1Font(dict, PDType1Font.FontName.HELVETICA);
        Assertions.assertThrows(IOException.class, () -> instance.hasExplicitWidth(0));
    }
}