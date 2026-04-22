package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.cos.COSName;

class FDFIconFit_getScaleType_Test {

    @Test
    void getScaleTypeReturnsProportionalWhenNotSet() throws Exception {
        // Setup: FDFIconFit instance = new FDFIconFit();
        FDFIconFit instance = new FDFIconFit();

        // Method calls:
        String actualScaleType = instance.getScaleType();

        // Assertions:
        assertEquals("P", actualScaleType);
    }

    @Test
    void getScaleTypeReturnsCustomValueWhenSet() throws Exception {
        // Setup: FDFIconFit instance = new FDFIconFit();
        FDFIconFit instance = new FDFIconFit();

        // Method calls:
        String customScale = "CustomScale";
        instance.setScaleType(customScale);
        String actualScaleType = instance.getScaleType();

        // Assertions:
        assertEquals(customScale, actualScaleType);
    }

    @Test
    void getScaleTypeReturnsProportionalWhenSetToNull() throws Exception {
        // Setup: FDFIconFit instance = new FDFIconFit();
        FDFIconFit instance = new FDFIconFit();

        // Method calls:
        instance.setScaleType((String) null);
        String actualScaleType = instance.getScaleType();

        // Assertions:
        assertEquals("P", actualScaleType);
    }
}