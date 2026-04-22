package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDPage_setMediaBox_Test {

    @Test
    void setMediaBoxWithNull() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDPage page = new PDPage(dictionary);
        PDRectangle initialMediaBox = new PDRectangle(100.0f, 200.0f);
        page.setMediaBox(initialMediaBox); // Set an initial value to ensure removal is tested

        // Method calls:
        page.setMediaBox((PDRectangle) null);
        org.apache.pdfbox.cos.COSBase retrievedMediaBox = dictionary.getItem(COSName.MEDIA_BOX);

        // Assertions:
        Assertions.assertNull(retrievedMediaBox, "MEDIA_BOX should be removed from the dictionary when set to null");
    }

    @Test
    void setMediaBoxWithValidPDRectangle() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDPage page = new PDPage(dictionary);
        PDRectangle newMediaBox = new PDRectangle(0.0f, 0.0f, 612.0f, 792.0f);

        // Method calls:
        page.setMediaBox(newMediaBox);
        org.apache.pdfbox.cos.COSBase retrievedMediaBox = dictionary.getItem(COSName.MEDIA_BOX);

        // Assertions:
        Assertions.assertNotNull(retrievedMediaBox, "MEDIA_BOX should not be null in the dictionary");
        Assertions.assertEquals(newMediaBox, page.getMediaBox(), "The retrieved mediaBox should be equal to the one set");
    }
}