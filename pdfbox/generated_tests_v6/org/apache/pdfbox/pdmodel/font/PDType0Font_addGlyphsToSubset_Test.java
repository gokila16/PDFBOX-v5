package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType0Font_addGlyphsToSubset_Test {

    @Test
    public void addGlyphsToSubset_happyPath() throws IOException {
        COSDictionary dict = new COSDictionary();
        PDType0Font instance = new PDType0Font(dict);
        Set<Integer> glyphIds = new HashSet<>();
        glyphIds.add(1);
        glyphIds.add(2);
        Assertions.assertDoesNotThrow(() -> instance.addGlyphsToSubset(glyphIds));
    }

    @Test
    public void addGlyphsToSubset_subsettingDisabled() throws Exception {
        COSDictionary dict = new COSDictionary();
        PDType0Font instance = new PDType0Font(dict);
        Assertions.assertThrows(IllegalStateException.class, () -> instance.addGlyphsToSubset(new HashSet<>()));
    }

    @Test
    public void addGlyphsToSubset_emptyGlyphIds() throws IOException {
        COSDictionary dict = new COSDictionary();
        PDType0Font instance = new PDType0Font(dict);
        Set<Integer> glyphIds = new HashSet<>();
        Assertions.assertDoesNotThrow(() -> instance.addGlyphsToSubset(glyphIds));
    }
}