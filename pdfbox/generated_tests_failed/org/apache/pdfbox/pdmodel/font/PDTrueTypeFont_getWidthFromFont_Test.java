package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.fontbox.ttf.TrueTypeFont;

public class PDTrueTypeFont_getWidthFromFont_Test {

    @Test
    public void testThrowsIOExceptionWhenCodeToGIDFails() throws Exception {
        // Setup: PDTrueTypeFont instance = new PDTrueTypeFont(/* COSDictionary */null);
        // The PDTrueTypeFont instance is configured such that its internal codeToGID(int) method
        // is set up to throw an IOException for any input code.
        PDTrueTypeFont instance = new PDTrueTypeFont(new COSDictionary()) { // Corrected: Provide a non-null COSDictionary
            @Override
            public int codeToGID(int code) throws IOException { // Corrected access modifier to public
                throw new IOException("Simulated IOException from codeToGID");
            }
        };

        // Method calls: instance.getWidthFromFont(0)
        // Assertions: assertThrows(IOException.class, () -> PDTrueTypeFont.getWidthFromFont(0));
        // Correcting the static call in the assertion lambda to an instance call.
        assertThrows(IOException.class, () -> {
            instance.getWidthFromFont(0);
        });
    }

    @Test
    public void testThrowsNullPointerExceptionWhenTrueTypeFontIsNull() throws Exception {
        // Scenario: Verifies that a NullPointerException is thrown if the internal ttf field is null.
        // Covers branches: Branch 2
        // Setup: PDTrueTypeFont instance = new PDTrueTypeFont(/* COSDictionary */null);
        // The PDTrueTypeFont instance is used without loading a TrueTypeFont,
        // ensuring its internal ttf field remains null.
        PDTrueTypeFont instance = new PDTrueTypeFont(new COSDictionary()); // Corrected: Provide a non-null COSDictionary
        // By default, the 'ttf' field is expected to be null if not explicitly initialized
        // in the constructor or other methods. This test relies on that default state.

        // Method calls: instance.getWidthFromFont(100)
        // Assertions: assertThrows(NullPointerException.class, () -> PDTrueTypeFont.getWidthFromFont(100));
        // Correcting the static call in the assertion lambda to an instance call.
        assertThrows(NullPointerException.class, () -> {
            instance.getWidthFromFont(100);
        });
    }
}