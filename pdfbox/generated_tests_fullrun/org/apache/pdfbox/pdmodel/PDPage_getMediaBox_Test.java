package org.apache.pdfbox.pdmodel;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPage_getMediaBox_Test {

    @Test
    public void getMediaBox_initializesFromCOSArray() throws Exception {
        // Setup:
        COSDictionary pageDictionary = new COSDictionary();
        List<Integer> rectValues = new ArrayList<>();
        rectValues.add(0);
        rectValues.add(0);
        rectValues.add(612);
        rectValues.add(792);
        COSArray mediaBoxArray = COSArray.ofCOSIntegers(rectValues);
        pageDictionary.setItem(COSName.MEDIA_BOX, mediaBoxArray);
        PDPage page = new PDPage(pageDictionary);

        // Method calls:
        PDRectangle result = page.getMediaBox();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertNotSame(PDRectangle.LETTER, result);
    }

    @Test
    public void getMediaBox_defaultsToLetterWhenNotFound() throws Exception {
        // Setup:
        COSDictionary pageDictionary = new COSDictionary(); // Empty dictionary, MEDIA_BOX will not be found
        PDPage page = new PDPage(pageDictionary);

        // Method calls:
        PDRectangle result = page.getMediaBox();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertSame(PDRectangle.LETTER, result);
    }

    @Test
    public void getMediaBox_defaultsToLetterWhenNotCOSArray() throws Exception {
        // Setup:
        COSDictionary pageDictionary = new COSDictionary();
        COSFloat nonArrayBase = new COSFloat(100.0f); // A COSBase but not a COSArray
        pageDictionary.setItem(COSName.MEDIA_BOX, nonArrayBase);
        PDPage page = new PDPage(pageDictionary);

        // Method calls:
        PDRectangle result = page.getMediaBox();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertSame(PDRectangle.LETTER, result);
    }

    @Test
    public void getMediaBox_returnsCachedValue() throws Exception {
        // Setup:
        COSDictionary pageDictionary = new COSDictionary();
        List<Integer> rectValues = new ArrayList<>();
        rectValues.add(0);
        rectValues.add(0);
        rectValues.add(612);
        rectValues.add(792);
        COSArray mediaBoxArray = COSArray.ofCOSIntegers(rectValues);
        pageDictionary.setItem(COSName.MEDIA_BOX, mediaBoxArray);
        PDPage page = new PDPage(pageDictionary);

        // Method calls:
        PDRectangle firstResult = page.getMediaBox();
        PDRectangle secondResult = page.getMediaBox();

        // Assertions:
        Assertions.assertNotNull(firstResult);
        Assertions.assertNotNull(secondResult);
        Assertions.assertSame(firstResult, secondResult);
        Assertions.assertNotSame(PDRectangle.LETTER, firstResult); // Ensure it's the custom one being cached
    }
}