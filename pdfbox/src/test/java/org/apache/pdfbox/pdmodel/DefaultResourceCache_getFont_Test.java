package org.apache.pdfbox.pdmodel;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class DefaultResourceCache_getFont_Test {

    @Test
    void getFont_notFoundInCache_returnsNull() throws Exception {
        // Setup:
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(null);

        // Method calls:
        PDFont actualFont = instance.getFont(indirect);

        // Assertions:
        Assertions.assertEquals(null, actualFont);
    }
}