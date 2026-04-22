package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRange;

public class FDFIconFit_getFractionalSpaceToAllocate_Test {

    @Test
    void getFractionalSpaceToAllocate_defaultValuesWhenNotSet() throws Exception {
        // Setup:
        FDFIconFit instance = new FDFIconFit();

        // Method calls:
        PDRange result = instance.getFractionalSpaceToAllocate();

        // Assertions:
        assertNotNull(result);
        assertEquals(0.5f, result.getMin(), 0.001f);
        assertEquals(0.5f, result.getMax(), 0.001f);
    }

    @Test
    void getFractionalSpaceToAllocate_returnsPreviouslySetValues() throws Exception {
        // Setup:
        FDFIconFit instance = new FDFIconFit();
        PDRange customRange = new PDRange();
        customRange.setMin(0.1f);
        customRange.setMax(0.9f);

        // Method calls:
        instance.setFractionalSpaceToAllocate(customRange);
        PDRange result = instance.getFractionalSpaceToAllocate();

        // Assertions:
        assertNotNull(result);
        assertEquals(0.1f, result.getMin(), 0.001f);
        assertEquals(0.9f, result.getMax(), 0.001f);
    }
}