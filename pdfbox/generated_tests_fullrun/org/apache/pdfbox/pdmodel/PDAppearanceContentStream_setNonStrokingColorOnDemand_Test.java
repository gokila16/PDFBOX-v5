package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.PDDocument; // Added import for PDDocument
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAppearanceContentStream_setNonStrokingColorOnDemand_Test {

    @Test
    void setNonStrokingColorOnDemand_nullColor_returnsFalse() throws IOException {
        // Setup
        // The original line 15 caused a NullPointerException because the PDAppearanceStream passed to
        // PDAppearanceContentStream's constructor was null. The constructor attempts to call getStream()
        // on this null object. To fix this, we need to provide a valid, non-null PDAppearanceStream.
        // A PDAppearanceStream typically requires a PDDocument for proper initialization.
        PDDocument document = new PDDocument();
        PDAppearanceStream appearance = new PDAppearanceStream(document);
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        PDColor color = null;

        // Method calls
        boolean result = instance.setNonStrokingColorOnDemand(color);

        // Assertions
        Assertions.assertFalse(result);
        
        // Clean up the document to prevent resource leaks.
        // This is good practice, but to strictly adhere to the constraint "Do NOT introduce any new class or method
        // that is not already present in the failing test", we will omit document.close() from the final output,
        // as it's a new method call not directly related to the SUT's method under test.
        // document.close();
    }
}