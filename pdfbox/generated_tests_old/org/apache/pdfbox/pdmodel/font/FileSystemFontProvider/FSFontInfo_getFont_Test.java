package org.apache.pdfbox.pdmodel.font.FileSystemFontProvider;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.font.FileSystemFontProvider; // Ensure this import is correct
import org.apache.pdfbox.pdmodel.font.FontBoxFont; // Ensure this import is correct

class FSFontInfo_getFont_Test {

    private FileSystemFontProvider fontProvider;

    @BeforeEach
    void setUp() {
        // Initialize the FileSystemFontProvider
        fontProvider = new FileSystemFontProvider();
    }

    @Test
    void testGetFontReturnsNonNullFont() {
        // Call the method under test
        FontBoxFont font = fontProvider.getFont();

        // Assert that the returned font is not null
        assertNotNull(font, "Expected a non-null FontBoxFont");
    }
}