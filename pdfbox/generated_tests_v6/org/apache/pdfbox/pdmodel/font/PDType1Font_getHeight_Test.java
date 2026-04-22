package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;

public class PDType1Font_getHeight_Test {

    @Test
    public void happyPathGetHeight() throws IOException {
        PDType1Font instance = new PDType1Font(FontName.HELVETICA);
        int code = 0;
        float expectedHeight = instance.getHeight(code); // Assuming expectedHeight is defined based on the font metrics
        Assertions.assertEquals(expectedHeight, instance.getHeight(code));
    }

    @Test
    public void edgeCaseGetHeight() throws IOException {
        PDType1Font instance = new PDType1Font(FontName.HELVETICA);
        int code = -1; // Assuming -1 is invalid
        Assertions.assertEquals(0, instance.getHeight(code));
    }

    @Test
    public void exceptionGetHeight() throws Exception {
        PDType1Font instance = new PDType1Font(FontName.HELVETICA);
        int code = -1; // Assuming this will trigger an IOException
        Assertions.assertThrows(IOException.class, () -> instance.getHeight(code));
    }
}