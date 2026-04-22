package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDTrueTypeFont;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDTrueTypeFont_getBoundingBox_Test {

    @Test
    void getBoundingBoxFirstCallReturnsValidBox() throws IOException {
        PDTrueTypeFont instance = new PDTrueTypeFont(new COSDictionary());
        BoundingBox result = instance.getBoundingBox();
        Assertions.assertNotNull(result);
        // Further assertions on the default or expected properties of the BoundingBox would be added here if known for a null COSDictionary.
    }

    @Test
    void getBoundingBoxSubsequentCallReturnsCachedBox() throws IOException {
        PDTrueTypeFont instance = new PDTrueTypeFont(new COSDictionary());
        BoundingBox result1 = instance.getBoundingBox();
        BoundingBox result2 = instance.getBoundingBox();
        Assertions.assertNotNull(result1);
        Assertions.assertSame(result1, result2);
    }
}