package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDFontDescriptor_setFontStretch_Test {

    @Test
    void setFontStretchWithValidStringThrowsNPE() throws Exception {
        // Scenario: Verify that calling setFontStretch with a valid string throws a NullPointerException when the internal dictionary is null.
        // Covers branches: Branch 1 (taken path)
        // Setup: PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);
        //        String fontStretch = "test";
        PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);
        String fontStretch = "test";

        // Method calls: instance.setFontStretch(fontStretch);
        // Assertions: Assertions.assertThrows(NullPointerException.class, () -> instance.setFontStretch(fontStretch));
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFontStretch(fontStretch));
    }

    @Test
    void setFontStretchWithNullStringThrowsNPE() throws Exception {
        // Scenario: Verify that calling setFontStretch with a null string throws a NullPointerException when the internal dictionary is null.
        // Covers branches: Branch 1 (not-taken path)
        // Setup: PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);
        //        String fontStretch = null;
        PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);
        String fontStretch = null;

        // Method calls: instance.setFontStretch(fontStretch);
        // Assertions: Assertions.assertThrows(NullPointerException.class, () -> instance.setFontStretch(fontStretch));
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFontStretch(fontStretch));
    }
}