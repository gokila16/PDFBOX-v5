package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.fontbox.ttf.TrueTypeFont;

public class PDTrueTypeFont_getWidthFromFont_Test {

    @Test
    public void happyPathGetWidthFromFont() throws IOException {
        PDTrueTypeFont instance = new PDTrueTypeFont((COSDictionary) null);
        int code = 65; // Assuming 65 corresponds to 'A'
        int gid = instance.codeToGID(code);
        TrueTypeFont ttf = instance.getTtf(); // Accessing the ttf through a public method
        float width = ttf.getAdvanceWidth(gid);
        float unitsPerEM = ttf.getUnitsPerEm();
        float result = instance.getWidthFromFont(code);
        float expectedWidth = width * 1000f / unitsPerEM; // Replace with actual expected value
        Assertions.assertEquals(expectedWidth, result, 0.01f);
    }

    @Test
    public void edgeCaseGetWidthFromFont() throws IOException {
        PDTrueTypeFont instance = new PDTrueTypeFont((COSDictionary) null);
        int code = 66; // Assuming 66 corresponds to 'B'
        int gid = instance.codeToGID(code);
        TrueTypeFont ttf = instance.getTtf(); // Accessing the ttf through a public method
        float width = ttf.getAdvanceWidth(gid);
        float unitsPerEM = 500; // Simulating a non-standard unitsPerEm
        float result = instance.getWidthFromFont(code);
        float expectedScaledWidth = width * 1000f / unitsPerEM; // Replace with actual expected value
        Assertions.assertEquals(expectedScaledWidth, result, 0.01f);
    }

    @Test
    public void exceptionGetWidthFromFont() throws Exception {
        PDTrueTypeFont instance = new PDTrueTypeFont((COSDictionary) null);
        int code = -1; // Invalid code
        Assertions.assertThrows(IOException.class, () -> instance.getWidthFromFont(code));
    }
}