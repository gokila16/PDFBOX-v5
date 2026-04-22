package org.apache.pdfbox.pdmodel.documentinterchange.prepress;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertEquals; // Added for content comparison
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;

public class PDBoxStyle_setGuideLineColor_Test {

    @Test
    public void setGuideLineColor_withNonNullColor_setsCorrectCOSArrayInDictionary() throws Exception {
        // Setup:
        PDBoxStyle instance = new PDBoxStyle();
        COSArray initialArrayForColor = new COSArray();
        initialArrayForColor.add(COSInteger.get(1));
        // PDColor is initialized with an array containing COSInteger.
        // However, the method under test calls color.toCOSArray(), which, as per the error message,
        // converts COSInteger to COSFloat (e.g., COSInt{1} becomes COSFloat{1.0}).
        PDColor color = new PDColor(initialArrayForColor, null);
        
        // Assuming PDBoxStyle has a public method getCOSObject() that returns its internal COSDictionary.
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();

        // Method calls:
        instance.setGuideLineColor(color);

        // Assertions:
        // The original assertion used assertSame, which checks for object identity.
        // The method under test stores the result of color.toCOSArray(), which is a new COSArray object.
        // Also, the error indicates a type mismatch (COSInt vs COSFloat) within the array elements.
        // To correctly verify the content, we should use assertEquals and compare against
        // the COSArray that PDColor.toCOSArray() actually produces.
        assertEquals(color.toCOSArray(), dictionary.getItem(COSName.C));
    }

    @Test
    public void setGuideLineColor_withNullColor_setsNullInDictionary() throws Exception {
        // Setup:
        PDBoxStyle instance = new PDBoxStyle();
        PDColor color = (PDColor) null; // Cast null as per constraint 7
        // Assuming PDBoxStyle has a public method getCOSObject() that returns its internal COSDictionary.
        COSDictionary dictionary = (COSDictionary) instance.getCOSObject();

        // Method calls:
        instance.setGuideLineColor(color);

        // Assertions:
        assertNull(dictionary.getItem(COSName.C));
    }
}