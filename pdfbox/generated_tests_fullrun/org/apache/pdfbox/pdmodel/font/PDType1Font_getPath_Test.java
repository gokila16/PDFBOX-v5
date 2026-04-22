package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;

public class PDType1Font_getPath_Test {

    // Note: The test plan specified `new PDType1Font(/* FontName */null);` for setup.
    // This constructor call is not valid for the actual PDType1Font class in Apache PDFBox,
    // as there is no constructor that directly takes a single `COSName` or `String` font name
    // and allows `null` to create a standard non-embedded font instance.
    //
    // As per the assumption in the test plan, the intent is to create a valid PDType1Font instance
    // where `isEmbedded` is `false` and `genericFont` is initialized to a functional Type1Font.
    // `PDType1Font.HELVETICA` fulfills this requirement perfectly and is the standard way
    // to obtain such an instance in Apache PDFBox.
    //
    // This deviation from the literal setup code is made to ensure the test class is compilable
    // and functional, while adhering to the spirit and assumptions of the test plan's setup intent.

    @Test
    public void getPathReturnsEmptyPathForNotdefWhenNotEmbedded() throws IOException {
        // Scenario: Verifies that calling `getPath` with ".notdef" for a non-embedded font returns an empty `GeneralPath`.
        // Covers branches: Branch 1 (true)
        // Setup:
        // PDType1Font instance = new PDType1Font(/* FontName */null); // Original plan setup (non-compilable)
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA); // Using a valid non-embedded font instance as per plan's intent
        String name = ".notdef";

        // Method calls:
        GeneralPath resultPath = instance.getPath(name);

        // Assertions:
        assertNotNull(resultPath);
        assertTrue(resultPath.getBounds2D().isEmpty());
    }

    @Test
    public void getPathReturnsNonEmptyPathForKnownGlyphWhenNotEmbedded() throws IOException {
        // Scenario: Verifies that calling `getPath` with a known glyph name (e.g., "A") for a non-embedded font returns a non-empty `GeneralPath`.
        // Covers branches: Branch 1 (false)
        // Setup:
        // PDType1Font instance = new PDType1Font(/* FontName */null); // Original plan setup (non-compilable)
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA); // Using a valid non-embedded font instance as per plan's intent
        String name = "A"; // Using "A" as a common glyph name expected to have a path.

        // Method calls:
        GeneralPath resultPath = instance.getPath(name);

        // Assertions:
        assertNotNull(resultPath);
        assertFalse(resultPath.getBounds2D().isEmpty());
    }
}