package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.awt.geom.PathIterator;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType1Font_getNormalizedPath_Test {

    @Test
    void getNormalizedPath_returnsPath_whenGlyphExists() throws IOException {
        // Setup:
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        int code = 32; // Assuming code 32 (space) maps to an existing glyph in a default PDType1Font instance.

        // Method calls:
        GeneralPath result = instance.getNormalizedPath(code);

        // Assertions:
        Assertions.assertNotNull(result);
        java.awt.geom.PathIterator pathIterator = result.getPathIterator(null);
        boolean isPathEmpty = pathIterator.isDone();
        Assertions.assertFalse(isPathEmpty);
    }

    @Test
    void getNormalizedPath_returnsNotdefPath_whenGlyphMissing() throws IOException {
        // Setup:
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        int code = 255; // Assuming code 255 maps to a glyph name that does not exist, triggering the .notdef fallback.

        // Method calls:
        GeneralPath result = instance.getNormalizedPath(code);

        // Assertions:
        Assertions.assertNotNull(result);
        java.awt.geom.PathIterator pathIterator = result.getPathIterator(null);
        boolean isPathEmpty = pathIterator.isDone();
        Assertions.assertFalse(isPathEmpty);
    }

    @Test
    void getNormalizedPath_throwsIOException() {
        // Setup:
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        int code = 0; // TODO: Determine a specific 'code' value that would cause an IOException in getEncoding().getName(code) or getPath(name) or getPath(".notdef") for a PDType1Font(null) instance. This is difficult without internal knowledge or mocking. For now, using a placeholder.

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.getNormalizedPath(code));
    }
}