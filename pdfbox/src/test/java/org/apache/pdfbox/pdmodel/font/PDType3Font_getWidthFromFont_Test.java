package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSDictionary; // Added import for COSDictionary

class PDType3Font_getWidthFromFont_Test {

    @Test
    void getWidthFromFontReturnsZeroForMissingChar() throws IOException {
        // Setup:
        // PDType3Font instance = new PDType3Font(/* COSDictionary */null);
        // As per rule 9, "NEVER pass bare null to an overloaded method — cast it as specified in the plan."
        // The plan specifies `/* COSDictionary */null`, implying a cast to COSDictionary.
        // Since COSDictionary is not imported, its fully qualified name must be used.
        // FIX: The previous instantiation with null COSDictionary caused a NullPointerException
        // in the PDType3Font constructor chain. A valid (even if empty) COSDictionary must be provided.
        PDType3Font instance = new PDType3Font(new COSDictionary());
        int code = 0;

        // Method calls:
        float result = instance.getWidthFromFont(code);

        // Assertions:
        Assertions.assertEquals(0.0f, result, 0.0f);
    }
}