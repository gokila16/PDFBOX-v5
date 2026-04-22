package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRange;

class FDFIconFit_getFractionalSpaceToAllocate_Test {

    @Test
    void getFractionalSpaceToAllocate_noExistingArray_returnsDefault() throws Exception {
        // Setup:
        FDFIconFit instance = new FDFIconFit();
        // No COSName.A entry is set in the FDFIconFit instance, so getCOSArray(COSName.A) will return null.

        // Method calls:
        PDRange result = instance.getFractionalSpaceToAllocate();

        // Assertions:
        assertEquals(0.5f, result.getMin(), 0.001f);
        assertEquals(0.5f, result.getMax(), 0.001f);
        COSArray internalArray = instance.getCOSArray(COSName.A);
        assertNotNull(internalArray);
        assertEquals(2, internalArray.toFloatArray().length); // Replaced .size()
        assertEquals(0.5f, internalArray.toFloatArray()[0], 0.001f);
        assertEquals(0.5f, internalArray.toFloatArray()[1], 0.001f);
    }

    @Test
    void getFractionalSpaceToAllocate_existingArray_returnsParsedValues() throws Exception {
        // Setup:
        FDFIconFit instance = new FDFIconFit();
        COSArray expectedArray = new COSArray();
        float[] values = {0.1f, 0.9f};
        expectedArray.setFloatArray(values);
        instance.setItem(COSName.A, expectedArray);

        // Method calls:
        PDRange result = instance.getFractionalSpaceToAllocate();

        // Assertions:
        assertEquals(0.1f, result.getMin(), 0.001f);
        assertEquals(0.9f, result.getMax(), 0.001f);
        COSArray internalArray = instance.getCOSArray(COSName.A);
        assertSame(expectedArray, internalArray);
        assertEquals(2, internalArray.toFloatArray().length); // Replaced .size()
        assertEquals(0.1f, internalArray.toFloatArray()[0], 0.001f);
        assertEquals(0.9f, internalArray.toFloatArray()[1], 0.001f);
    }
}