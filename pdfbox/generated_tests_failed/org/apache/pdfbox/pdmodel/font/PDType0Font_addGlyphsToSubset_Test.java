package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.apache.pdfbox.cos.COSDictionary;

class PDType0Font_addGlyphsToSubset_Test
{
    // Helper class to allow instantiation of PDType0Font with a null COSDictionary
    // and potentially control its internal state for testing purposes,
    // specifically to satisfy the willBeSubset() assumption.
    // Since we cannot mock and must use the exact constructor,
    // this is a common pattern in PDFBox tests to extend and override behavior.
    private static class TestPDType0Font extends PDType0Font
    {
        private boolean subsettingEnabled;

        public TestPDType0Font(COSDictionary fontDictionary, boolean subsettingEnabled) throws IOException
        {
            super(fontDictionary);
            this.subsettingEnabled = subsettingEnabled;
        }

        @Override
        public boolean willBeSubset()
        {
            return subsettingEnabled;
        }
    }

    @Test
    void addGlyphsToSubset_subsettingDisabled_throwsIllegalStateException() throws IOException
    {
        // Setup:
        // Using the TestPDType0Font to explicitly set willBeSubset() to false
        // as required by the test scenario.
        // FIX: Provide a non-null COSDictionary to prevent NullPointerException during font initialization.
        PDType0Font instance = new TestPDType0Font(new COSDictionary(), false);
        Set<Integer> glyphIds = new HashSet<>();

        // Method calls:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.addGlyphsToSubset(glyphIds));
    }

    @Test
    void addGlyphsToSubset_subsettingEnabled_addsGlyphsSuccessfully() throws Exception
    {
        // Setup:
        // Using the TestPDType0Font to explicitly set willBeSubset() to true
        // as required by the test scenario and the critical assumption.
        // FIX: Provide a non-null COSDictionary to prevent NullPointerException during font initialization.
        PDType0Font instance = new TestPDType0Font(new COSDictionary(), true);
        Set<Integer> glyphIds = new HashSet<>();
        glyphIds.add(1);
        glyphIds.add(2);

        // Method calls:
        Assertions.assertDoesNotThrow(() -> instance.addGlyphsToSubset(glyphIds));
    }
}