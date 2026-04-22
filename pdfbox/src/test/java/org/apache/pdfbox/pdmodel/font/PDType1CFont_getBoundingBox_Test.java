package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType1CFont;

public class PDType1CFont_getBoundingBox_Test {

    @Test
    void getBoundingBox_firstCall_initializesAndReturnsBoundingBox() throws IOException {
        // Setup: PDType1CFont instance = new PDType1CFont(/* COSDictionary */null);
        PDType1CFont instance = new PDType1CFont(new COSDictionary());

        // Method calls: BoundingBox result = instance.getBoundingBox();
        BoundingBox result = instance.getBoundingBox();

        // Assertions: Assertions.assertNotNull(result);
        Assertions.assertNotNull(result);
    }

    @Test
    void getBoundingBox_subsequentCall_returnsSameInstance() throws IOException {
        // Setup: PDType1CFont instance = new PDType1CFont(/* COSDictionary */null);
        PDType1CFont instance = new PDType1CFont(new COSDictionary());

        // Method calls:
        // BoundingBox firstResult = instance.getBoundingBox();
        // BoundingBox secondResult = instance.getBoundingBox();
        BoundingBox firstResult = instance.getBoundingBox();
        BoundingBox secondResult = instance.getBoundingBox();

        // Assertions: Assertions.assertSame(firstResult, secondResult);
        Assertions.assertSame(firstResult, secondResult);
    }
}