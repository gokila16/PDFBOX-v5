package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.apache.fontbox.FontBoxFont; // Import the correct FontBoxFont class
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Mock class to replace FontBoxFont for testing purposes
class MockFontBoxFont extends FontBoxFont {
    private String name;

    public MockFontBoxFont(String name) {
        super(); // Call the superclass constructor
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MockFontBoxFont)) return false;
        MockFontBoxFont other = (MockFontBoxFont) obj;
        return name.equals(other.name);
    }
}

class PDCIDFontType0_getFontBoxFont_Test {

    private PDCIDFontType0 cidFontType0;
    private MockFontBoxFont embeddedFont;
    private MockFontBoxFont substitutedFont;

    @BeforeEach
    void setUp() {
        // Initialize the MockFontBoxFont instances for testing
        embeddedFont = new MockFontBoxFont("EmbeddedFont");
        substitutedFont = new MockFontBoxFont("SubstitutedFont");
    }

    @Test
    void testGetFontBoxFontReturnsEmbeddedFontWhenCidFontIsNotNull() {
        // Arrange
        cidFontType0 = new PDCIDFontType0(embeddedFont, null);

        // Act
        FontBoxFont resultFont = cidFontType0.getFontBoxFont(); // Use FontBoxFont type

        // Assert
        assertNotNull(resultFont, "The returned font should not be null when cidFont is provided.");
        assertEquals(embeddedFont, resultFont, "The returned font should be the embedded font.");
    }

    @Test
    void testGetFontBoxFontReturnsSubstitutedFontWhenCidFontIsNull() {
        // Arrange
        cidFontType0 = new PDCIDFontType0(null, substitutedFont);

        // Act
        FontBoxFont resultFont = cidFontType0.getFontBoxFont(); // Use FontBoxFont type

        // Assert
        assertNotNull(resultFont, "The returned font should not be null when cidFont is null.");
        assertEquals(substitutedFont, resultFont, "The returned font should be the substituted font.");
    }
}