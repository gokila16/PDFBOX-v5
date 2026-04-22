package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType1Font_getNormalizedPath_Test {

    @Test
    public void getNormalizedPathReturnsPathForKnownGlyph() throws IOException {
        // Setup:
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        int code = 65; // ASCII 'A', which is present in Helvetica and maps to "A" via StandardEncoding

        // Method calls:
        GeneralPath result = instance.getNormalizedPath(code);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());
    }

    @Test
    public void getNormalizedPathReturnsNotdefPathWhenGlyphNotFound() throws IOException {
        // Setup:
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.SYMBOL);
        
        // Code 128 maps to "Adieresis" in SymbolEncoding, which is plausible to be missing in some Symbol fonts.
        int codeForMissingGlyph1 = 128; 
        // Code 256 is outside the standard 8-bit range for SymbolEncoding, ensuring a missing glyph.
        int codeForMissingGlyph2 = 256; 

        // Method calls:
        GeneralPath resultForMissing1 = instance.getNormalizedPath(codeForMissingGlyph1);
        GeneralPath resultForMissing2 = instance.getNormalizedPath(codeForMissingGlyph2);

        // Assertions:
        Assertions.assertNotNull(resultForMissing1);
        Assertions.assertFalse(resultForMissing1.isEmpty());
        Assertions.assertNotNull(resultForMissing2);
        Assertions.assertFalse(resultForMissing2.isEmpty());
        
        // Assert that both calls, when a glyph is not found, return the same .notdef path.
        // Comparing bounds is a reasonable proxy for path equality in this context.
        Assertions.assertEquals(resultForMissing1.getBounds2D(), resultForMissing2.getBounds2D());
    }
}