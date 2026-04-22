package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class PDType0Font_addGlyphsToSubset_Test {

    private PDType0Font font;
    private MockCOSDictionary embedder;

    @BeforeEach
    void setUp() {
        embedder = new MockCOSDictionary();
        font = new PDType0Font(embedder); // Use the mock COSDictionary
    }

    @Test
    void testAddGlyphsToSubset_WithValidGlyphIds_ShouldAddGlyphs() {
        // Arrange
        Set<Integer> glyphIds = new HashSet<>();
        glyphIds.add(1);
        glyphIds.add(2);
        glyphIds.add(3);

        // Act
        font.addGlyphsToSubset(glyphIds);

        // Assert
        assertTrue(embedder.getAddedGlyphIds().containsAll(glyphIds), "The glyph IDs should be added to the embedder.");
    }

    @Test
    void testAddGlyphsToSubset_WhenSubsettingDisabled_ShouldThrowException() {
        // Arrange
        Set<Integer> glyphIds = new HashSet<>();
        glyphIds.add(1);

        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            font.addGlyphsToSubset(glyphIds);
        });
        assertEquals("This font was created with subsetting disabled", exception.getMessage());
    }

    // Mock class to simulate the COSDictionary behavior
    private static class MockCOSDictionary extends COSDictionary {
        private final Set<Integer> addedGlyphIds = new HashSet<>();

        void addGlyphIds(Set<Integer> glyphIds) {
            addedGlyphIds.addAll(glyphIds);
        }

        Set<Integer> getAddedGlyphIds() {
            return addedGlyphIds;
        }
    }
}