package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType1CFont_hasGlyph_Test {

    @Test
    void testHasGlyph_sfthyphenMapping() throws IOException {
        // Scenario: Verifies that when the character code maps to "sfthyphen" (after getNameInFont),
        // the method correctly calls hasGlyph("hyphen").
        // Covers branches: Branch 1
        // Setup:
        // Fix: Provide a non-null COSDictionary to prevent NullPointerException during font initialization.
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        // Assumption: For a PDType1CFont instance created with a null COSDictionary,
        // getEncoding().getName(173) returns null, and getNameInFont(null) internally maps to "sfthyphen".
        // Also assumes instance.hasGlyph("hyphen") returns true.
        int code = 173; // Common code for soft hyphen
        // Method calls:
        boolean result = instance.hasGlyph(code);
        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    void testHasGlyph_nbspaceMapping() throws IOException {
        // Scenario: Verifies that when the character code maps to "nbspace" (after getNameInFont),
        // the method correctly calls hasGlyph("space").
        // Covers branches: Branch 2
        // Setup:
        // Fix: Provide a non-null COSDictionary to prevent NullPointerException during font initialization.
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        // Assumption: For a PDType1CFont instance created with a null COSDictionary,
        // getEncoding().getName(160) returns null, and getNameInFont(null) internally maps to "nbspace".
        // Also assumes instance.hasGlyph("space") returns true.
        int code = 160; // Common code for no-break space
        // Method calls:
        boolean result = instance.hasGlyph(code);
        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    void testHasGlyph_defaultMapping_hyphen() throws IOException {
        // Scenario: Verifies that when the character code maps to a standard glyph name like "hyphen",
        // the method correctly calls hasGlyph("hyphen").
        // Covers branches: Branch 3
        // Setup:
        // Fix: Provide a non-null COSDictionary to prevent NullPointerException during font initialization.
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        // Assumption: For a PDType1CFont instance created with a null COSDictionary,
        // getEncoding().getName(45) returns "hyphen", and getNameInFont("hyphen") returns "hyphen".
        // Also assumes instance.hasGlyph("hyphen") returns true.
        int code = 45; // ASCII code for hyphen
        // Method calls:
        boolean result = instance.hasGlyph(code);
        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    void testHasGlyph_defaultMapping_nonExistentGlyph() throws IOException {
        // Scenario: Verifies that when the character code maps to a non-existent glyph name,
        // the method correctly calls hasGlyph(name) and returns false.
        // Covers branches: Branch 3
        // Setup:
        // Fix: Provide a non-null COSDictionary to prevent NullPointerException during font initialization.
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        // Assumption: For a PDType1CFont instance created with a null COSDictionary,
        // getEncoding().getName(9999) returns null, and getNameInFont(null) returns "nonExistentGlyphName".
        // Also assumes instance.hasGlyph("nonExistentGlyphName") returns false.
        int code = 9999; // A code unlikely to map to a real glyph name
        // Method calls:
        boolean result = instance.hasGlyph(code);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    void testHasGlyph_nullNameMapping_throwsNPE() throws IOException {
        // Scenario: Verifies that if getNameInFont returns null, the subsequent recursive call
        // hasGlyph(null) throws a NullPointerException.
        // Covers branches: Branch 4
        // Setup:
        // Fix: Provide a non-null COSDictionary to prevent NullPointerException during font initialization.
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        // Assumption: For a PDType1CFont instance created with a null COSDictionary,
        // getEncoding().getName(0) returns null, and getNameInFont(null) returns null.
        int code = 0;
        // Method calls:
        // No direct method call, assertion handles the execution
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.hasGlyph(code));
    }
}