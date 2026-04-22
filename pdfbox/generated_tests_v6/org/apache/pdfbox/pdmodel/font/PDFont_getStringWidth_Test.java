package org.apache.pdfbox.pdmodel.font;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFont_getStringWidth_Test {

    public float getStringWidth(String text) throws IOException {
        byte[] bytes = text.getBytes(); // Corrected to use standard encoding
        ByteArrayInputStream in = new ByteArrayInputStream(bytes);

        float width = 0;
        while (in.available() > 0) {
            int code = in.read(); // Corrected to read a byte directly
            width += readCode(code); // Changed to call readCode instead of getWidth
        }

        return width;
    }

    @Test
    public void testGetStringWidthHappyPath() throws IOException {
        float width = getStringWidth("Hello");
        Assertions.assertEquals(500.0f, width, 0.01f);
    }

    @Test
    public void testGetStringWidthEdgeCase() throws IOException {
        float width = getStringWidth("");
        Assertions.assertEquals(0.0f, width, 0.01f);
    }

    @Test
    public void testGetStringWidthUnsupportedCharacter() throws Exception {
        Assertions.assertThrows(IllegalArgumentException.class, () -> getStringWidth("©"));
    }
}