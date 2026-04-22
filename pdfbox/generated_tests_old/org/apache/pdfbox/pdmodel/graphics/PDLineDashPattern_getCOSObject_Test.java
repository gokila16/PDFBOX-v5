package org.apache.pdfbox.pdmodel.graphics;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSInteger;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDLineDashPattern_getCOSObject_Test {

    @Test
    public void testGetCOSObject() {
        // Arrange
        float[] dashArray = {2.0f, 1.0f}; // Example dash pattern
        int phase = 0; // Example phase
        PDLineDashPattern lineDashPattern = new PDLineDashPattern(dashArray, phase);

        // Act
        COSBase result = lineDashPattern.getCOSObject();

        // Assert
        assertEquals(COSArray.class, result.getClass(), "The result should be a COSArray.");
        COSArray cosArray = (COSArray) result;

        // Verify the first element is the pattern array
        COSBase patternArray = cosArray.get(0);
        assertEquals(COSArray.class, patternArray.getClass(), "The first element should be a COSArray for the pattern.");
        
        // Create a COSArray from the dashArray
        COSArray expectedPatternArray = new COSArray();
        for (float dash : dashArray) {
            expectedPatternArray.add(new COSFloat(dash)); // Use COSFloat for float values
        }
        
        assertEquals(expectedPatternArray, patternArray, "The pattern array should match the expected dash pattern.");

        // Verify the second element is the phase
        COSBase phaseValue = cosArray.get(1);
        assertEquals(COSInteger.get(phase), phaseValue, "The second element should match the expected phase value.");
    }
}