package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;

class PDCIDFontType0_codeToGID_Test {

    private PDCIDFontType0 cidFontType0;

    @BeforeEach
    void setUp() {
        // Create a dummy COSDictionary to pass to the PDCIDFontType0 constructor
        COSDictionary cosDictionary = new COSDictionary();
        cidFontType0 = new PDCIDFontType0(cosDictionary, null); // Passing null for PDType0Font
    }

    @Test
    void testCodeToGID_WithValidCode_ReturnsSameCode() {
        int code = 150; // Example code

        // Call the method under test
        int actualGID = cidFontType0.codeToGID(code);

        // Assert that the actual GID matches the expected GID (which is the same as the code in this case)
        assertEquals(code, actualGID, "The GID returned should match the input code.");
    }
}