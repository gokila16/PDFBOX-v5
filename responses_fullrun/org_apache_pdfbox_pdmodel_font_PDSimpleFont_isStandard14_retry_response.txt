package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.apache.pdfbox.pdmodel.font.PDSimpleFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;

public class PDSimpleFont_isStandard14_Test {

    @Test
    void isStandard14_forHelveticaFont() throws Exception {
        // Setup:
        PDSimpleFont instance = new PDType1Font(FontName.HELVETICA);

        // Method calls:
        boolean result = instance.isStandard14();

        // Assertions:
        assertTrue(result);
    }
}