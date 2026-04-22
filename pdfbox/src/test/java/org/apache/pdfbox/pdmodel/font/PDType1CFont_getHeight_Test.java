package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType1CFont_getHeight_Test {

    /**
     * Scenario: `cffFont` is null and `glyphHeights` does not contain the glyph name,
     * leading to an early return of 0.
     * Covers branches: Branch 1 (taken), Branch 2 (taken)
     */
    @Test
    void getHeight_cffFontIsNull_returnsZero() throws IOException {
        // Setup:
        // The constructor PDType1CFont((COSDictionary) null) is assumed to initialize
        // 'cffFont' to null and 'glyphHeights' to an empty map, allowing this branch to be tested
        // without violating the "Do NOT access private fields or methods" constraint.
        PDType1CFont instance = new PDType1CFont((COSDictionary) null);
        int code = 0; // Assuming codeToName(0) returns a name not in glyphHeights

        // Method calls:
        float result = instance.getHeight(code);

        // Assertions:
        Assertions.assertEquals(0.0f, result);
    }
}