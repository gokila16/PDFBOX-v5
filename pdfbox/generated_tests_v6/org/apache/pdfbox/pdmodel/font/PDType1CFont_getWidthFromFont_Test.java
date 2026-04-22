package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType1CFont_getWidthFromFont_Test {

    @Test
    public void getWidthFromFont_happyPath() throws IOException {
        COSDictionary dict = new COSDictionary(); // Create a new COSDictionary
        PDType1CFont instance = new PDType1CFont(dict);
        int code = 65; // Example code for 'A'
        float expectedWidth = 600; // Example expected width
        float delta = 0.1f; // Acceptable delta for floating point comparison
        float width = instance.getWidthFromFont(code);
        Assertions.assertEquals(expectedWidth, width, delta);
    }

    @Test
    public void getWidthFromFont_edgeCase() throws IOException {
        COSDictionary dict = new COSDictionary(); // Create a new COSDictionary
        PDType1CFont instance = new PDType1CFont(dict);
        int code = 32; // Example edge case code for space
        float expectedEdgeWidth = 200; // Example expected width for edge case
        float delta = 0.1f; // Acceptable delta for floating point comparison
        float width = instance.getWidthFromFont(code);
        Assertions.assertEquals(expectedEdgeWidth, width, delta);
    }

    @Test
    public void getWidthFromFont_invalidCode() throws Exception {
        COSDictionary dict = new COSDictionary(); // Create a new COSDictionary
        PDType1CFont instance = new PDType1CFont(dict);
        int invalidCode = -1; // Example invalid code
        Assertions.assertThrows(IOException.class, () -> instance.getWidthFromFont(invalidCode));
    }
}