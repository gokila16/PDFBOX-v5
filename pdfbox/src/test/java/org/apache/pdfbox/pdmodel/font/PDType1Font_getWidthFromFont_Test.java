package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.Point2D;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType1Font_getWidthFromFont_Test {

    @Test
    public void returns250WhenNotEmbeddedAndNotdef() throws IOException {
        // Scenario: Verify that the method returns 250 when the font is not embedded and the character code maps to ".notdef".
        // Covers branches: Branch 1
        // Setup:
        PDType1Font instance = new PDType1Font(/* FontName */null);
        int code = 0; // Assuming code 0 maps to ".notdef" for the default font and encoding.
        // Method calls:
        float result = instance.getWidthFromFont(code);
        // Assertions:
        Assertions.assertEquals(250f, result, 0.001f);
    }

    @Test
    public void returnsTransformedWidthForSpaceCharacter() throws IOException {
        // Scenario: Verify that the method returns the correctly transformed width for a space character when it does not map to ".notdef".
        // Covers branches: Branch 2
        // Setup:
        PDType1Font instance = new PDType1Font(/* FontName */null);
        int code = 32; // ASCII for space, commonly maps to "space" in standard encodings.
        // Assumption: For PDType1Font(null) (e.g., Helvetica), isEmbedded is false,
        // codeToName(32) returns "space", genericFont.getWidth("space") returns 250f (in font units),
        // and fontMatrixTransform applies a scaling of 0.001 to the x-coordinate.
        // Thus, the expected transformed width is 250 * 0.001 = 0.25f.
        // Method calls:
        float result = instance.getWidthFromFont(code);
        // Assertions:
        Assertions.assertEquals(0.25f, result, 0.001f);
    }
}