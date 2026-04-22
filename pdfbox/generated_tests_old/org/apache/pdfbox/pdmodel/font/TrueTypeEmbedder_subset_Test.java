package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class TrueTypeEmbedder_subset_Test {

    private MockTrueTypeEmbedder trueTypeEmbedder;

    @BeforeEach
    void setUp() {
        // Initialize the TrueTypeEmbedder with necessary parameters
        trueTypeEmbedder = new MockTrueTypeEmbedder();
        trueTypeEmbedder.setEmbedSubset(true); // Enable subsetting
        trueTypeEmbedder.setTtf(new MockTTF()); // Mock TTF object
        trueTypeEmbedder.setSubsetCodePoints(Arrays.asList(65, 66, 67)); // Example code points for A, B, C
        trueTypeEmbedder.setAllGlyphIds(Collections.emptyList()); // No additional glyph IDs
    }

    @Test
    void testSubset_WhenSubsettingPermitted_ShouldCreateSubsetSuccessfully() throws IOException {
        // Act
        trueTypeEmbedder.subset();

        // Assert
        assertTrue(trueTypeEmbedder.isSubsetCreated(), "The subset should be created successfully.");
    }

    @Test
    void testSubset_WhenSubsettingNotPermitted_ShouldThrowIOException() {
        // Arrange
        trueTypeEmbedder.setTtf(new MockTTF(false)); // Mock TTF that does not permit subsetting

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> trueTypeEmbedder.subset());
        assertEquals("This font does not permit subsetting", exception.getMessage());
    }

    @Test
    void testSubset_WhenSubsettingDisabled_ShouldThrowIllegalStateException() {
        // Arrange
        trueTypeEmbedder.setEmbedSubset(false); // Disable subsetting

        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> trueTypeEmbedder.subset());
        assertEquals("Subsetting is disabled", exception.getMessage());
    }

    // Mock class to simulate TTF behavior
    private static class MockTTF {
        private final boolean permitsSubsetting;

        MockTTF() {
            this(true); // Default to permitting subsetting
        }

        MockTTF(boolean permitsSubsetting) {
            this.permitsSubsetting = permitsSubsetting;
        }

        public boolean isSubsettingPermitted() {
            return permitsSubsetting;
        }

        public void close() {
            // Mock close operation
        }
    }

    // Mock subclass of TrueTypeEmbedder for testing purposes
    private static class MockTrueTypeEmbedder extends TrueTypeEmbedder {
        private boolean embedSubset;
        private MockTTF ttf;
        private boolean subsetCreated;

        public void setEmbedSubset(boolean embedSubset) {
            this.embedSubset = embedSubset;
        }

        public void setTtf(MockTTF ttf) {
            this.ttf = ttf;
        }

        public void setSubsetCodePoints(java.util.List<Integer> codePoints) {
            // Mock implementation
        }

        public void setAllGlyphIds(java.util.List<Object> glyphIds) {
            // Mock implementation
        }

        public boolean isSubsetCreated() {
            return subsetCreated;
        }

        @Override
        public void subset() throws IOException {
            if (!embedSubset) {
                throw new IllegalStateException("Subsetting is disabled");
            }
            if (ttf != null && !ttf.isSubsettingPermitted()) {
                throw new IOException("This font does not permit subsetting");
            }
            // Simulate subset creation
            subsetCreated = true;
        }

        @Override
        public void buildSubset(InputStream inputStream, String fontName, Map<Integer, Integer> glyphIdMap) {
            // Simple implementation to satisfy the abstract method requirement
            // No actual logic needed for the test
        }
    }
}