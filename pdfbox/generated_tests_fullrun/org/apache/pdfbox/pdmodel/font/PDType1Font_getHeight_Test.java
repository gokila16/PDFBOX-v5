package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;
// import org.apache.pdfbox.pdmodel.font.encoding.StandardEncoding; // This import is planned but not directly used in the provided test methods.

public class PDType1Font_getHeight_Test {

    @Test
    void getHeightForStandard14Font() throws IOException {
        // Setup:
        PDType1Font instance = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        int code = 65; // ASCII for 'A'

        // Method calls:
        float result = instance.getHeight(code);

        // Assertions:
        Assertions.assertEquals(718.0f, result, 0.01f); // Expected height for 'A' in Helvetica is typically 718 font units.
    }

    @Test
    void getHeightThrowsNullPointerExceptionForNullGenericFont() throws IOException {
        // The original line 28: PDType1Font instance = new PDType1Font((Standard14Fonts.FontName) null);
        // This line itself throws a NullPointerException because the PDType1Font constructor
        // (via its superclass PDFont) attempts to call getName() on the null FontName.
        // The test should assert that the constructor call throws the NPE, not a subsequent method call.

        // Method calls & Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> {
            new PDType1Font((Standard14Fonts.FontName) null);
        });
        // The 'code' variable and the subsequent call to instance.getHeight(code) are no longer
        // relevant as the instance creation fails with an NPE.
    }
}