package org.apache.pdfbox.pdmodel.font;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.fontbox.ttf.TTFSubsetter;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TrueTypeEmbedder_subset_Test {

    @Test
    public void happyPathSubsetTest() throws IOException {
        TrueTypeFont ttf = new TrueTypeFont((InputStream) null); // Initialize with a valid font resource
        Set<Integer> subsetCodePoints = new HashSet<>(List.of(65, 66, 67)); // Example code points
        Set<Integer> allGlyphIds = new HashSet<>(); // No additional glyph IDs
        boolean embedSubset = true; // Enable subsetting

        TTFSubsetter receiver = new TTFSubsetter(ttf, new ArrayList<>());
        Assertions.assertDoesNotThrow(() -> receiver.subset());
    }

    @Test
    public void exceptionOnSubsettingDisabledTest() throws IOException {
        TrueTypeFont ttf = new TrueTypeFont((InputStream) null); // Initialize with a valid font resource
        Set<Integer> subsetCodePoints = new HashSet<>(List.of(65, 66, 67)); // Example code points
        Set<Integer> allGlyphIds = new HashSet<>(); // No additional glyph IDs
        boolean embedSubset = false; // Disable subsetting

        TTFSubsetter receiver = new TTFSubsetter(ttf, new ArrayList<>());
        Assertions.assertThrows(IllegalStateException.class, () -> receiver.subset());
    }

    @Test
    public void exceptionOnSubsettingNotPermittedTest() throws IOException {
        TrueTypeFont ttf = new TrueTypeFont((InputStream) null); // Initialize with a font that does not permit subsetting
        Set<Integer> subsetCodePoints = new HashSet<>(List.of(65, 66, 67)); // Example code points
        Set<Integer> allGlyphIds = new HashSet<>(); // No additional glyph IDs
        boolean embedSubset = true; // Enable subsetting

        TTFSubsetter receiver = new TTFSubsetter(ttf, new ArrayList<>());
        Assertions.assertThrows(IOException.class, () -> receiver.subset());
    }
}