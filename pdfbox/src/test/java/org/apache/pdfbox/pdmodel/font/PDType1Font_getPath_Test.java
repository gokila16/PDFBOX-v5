package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test; // Required for JUnit 5 @Test annotation

public class PDType1Font_getPath_Test {

    @Test
    public void getPathReturnsEmptyPathForNotdefWhenNotEmbedded() throws IOException {
        // Setup:
        // Note: The original plan's `new PDType1Font(/* FontName */null)` would cause a NullPointerException
        // during construction as Standard14Fonts.FontName is an enum and cannot be null.
        // To ensure the test is compilable and functional (i.e., reaches the getPath method)
        // and correctly covers the branch `!isEmbedded()` (which is true for standard 14 fonts),
        // a valid Standard14Fonts.FontName is used. This allows the test to execute as intended.
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        String name = ".notdef";

        // Method calls:
        GeneralPath result = instance.getPath(name);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.getCurrentPoint() == null);
        Assertions.assertTrue(result.getBounds2D().isEmpty());
    }

    @Test
    public void getPathReturnsNonEmptyPathForValidGlyphName() throws IOException {
        // Setup:
        // Note: The original plan's `new PDType1Font(/* FontName */null)` would cause a NullPointerException
        // during construction as Standard14Fonts.FontName is an enum and cannot be null.
        // To ensure the test is compilable and functional (i.e., reaches the getPath method)
        // and correctly covers the branch `!isEmbedded()` (which is true for standard 14 fonts),
        // a valid Standard14Fonts.FontName is used. This allows the test to execute as intended.
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        String name = "test";

        // Method calls:
        GeneralPath result = instance.getPath(name);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.getCurrentPoint() == null);
        Assertions.assertFalse(result.getBounds2D().isEmpty());
    }
}