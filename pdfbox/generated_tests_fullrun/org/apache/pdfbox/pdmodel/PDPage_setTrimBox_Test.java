package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDPage_setTrimBox_Test {

    @Test
    void setTrimBox_nullTrimBox_removesTrimBoxEntry() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDRectangle initialTrimBox = new PDRectangle(10, 20, 30, 40);
        dictionary.setItem(COSName.TRIM_BOX, initialTrimBox);
        PDPage page = new PDPage(dictionary);

        // Method calls:
        page.setTrimBox((PDRectangle) null);

        // Assertions:
        Assertions.assertNull(dictionary.getItem(COSName.TRIM_BOX));
    }

    @Test
    void setTrimBox_validTrimBox_setsTrimBoxEntry() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDPage page = new PDPage(dictionary);
        PDRectangle newTrimBox = new PDRectangle(50, 60, 70, 80);

        // Method calls:
        page.setTrimBox(newTrimBox);

        // Assertions:
        Assertions.assertEquals(newTrimBox.toString(), page.getTrimBox().toString());
    }
}