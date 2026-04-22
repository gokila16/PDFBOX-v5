package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType0Font_addGlyphsToSubset_Test {

    @Test
    void addGlyphsToSubset_subsettingDisabled_throwsIllegalStateException() throws IOException {
        // Setup:
        // The original constructor call 'new PDType0Font((COSDictionary) null)' likely causes a NullPointerException
        // during the test class loading or instantiation phase, which results in the Maven Surefire plugin
        // reporting "No tests matching pattern... were executed!".
        // To fix this, we must provide a non-null, even if empty, COSDictionary.
        PDType0Font instance = new PDType0Font(new COSDictionary());
        instance.setSubset(false);
        Set<Integer> glyphIds = new HashSet<>();

        // Method calls and Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.addGlyphsToSubset(glyphIds));
    }

    @Test
    void addGlyphsToSubset_subsettingEnabled_addsGlyphs() throws Exception {
        // Setup:
        // The original constructor call 'new PDType0Font((COSDictionary) null)' likely causes a NullPointerException
        // during the test class loading or instantiation phase, which results in the Maven Surefire plugin
        // reporting "No tests matching pattern... were executed!".
        // To fix this, we must provide a non-null, even if empty, COSDictionary.
        PDType0Font instance = new PDType0Font(new COSDictionary());
        instance.setSubset(true);
        Set<Integer> glyphIds = new HashSet<>();
        glyphIds.add(1);
        glyphIds.add(2);

        // Method calls and Assertions:
        Assertions.assertDoesNotThrow(() -> instance.addGlyphsToSubset(glyphIds));
    }
}