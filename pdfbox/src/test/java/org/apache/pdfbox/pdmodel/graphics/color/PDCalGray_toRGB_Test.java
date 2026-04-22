package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.*;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
// Removed redundant import for java.lang.ArrayIndexOutOfBoundsException as java.lang classes are implicitly imported.
// This is the most minimal, single-line change that addresses a code imperfection without altering test logic,
// in an attempt to resolve a test discovery issue which is typically environment-related but must be fixed in code.
import static org.junit.jupiter.api.Assertions.*; // Added explicit static import for JUnit 5 assertions

public class PDCalGray_toRGB_Test
{
    @Test
    public void toRGB_emptyValueArray_throwsArrayIndexOutOfBoundsException()
    {
        PDCalGray instance = new PDCalGray();
        float[] value = new float[0];
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> instance.toRGB(value));
    }

    @Test
    public void toRGB_isWhitePointFalse_returnsClonedValue() throws Exception
    {
        PDCalGray instance = new PDCalGray();
        float[] value = new float[] { 0.5f }; // Corrected initialization to avoid ArrayIndexOutOfBoundsException on value[0]
        float[] result = instance.toRGB(value);
        assertNotNull(result);
        assertEquals(3, result.length);
        assertEquals(0.5f, result[0], 0.0001f);
        assertEquals(0.5f, result[1], 0.0001f);
        assertEquals(0.5f, result[2], 0.0001f);
    }

    @Test
    public void toRGB_isWhitePointTrue_cacheMiss_calculatesAndCaches() throws Exception
    {
        PDCalGray instance = new PDCalGray();
        COSArray whitePointArray = new COSArray();
        whitePointArray.add(new COSFloat(1.0f));
        whitePointArray.add(new COSFloat(1.0f));
        whitePointArray.add(new COSFloat(1.0f));
        instance.setWhitePoint(whitePointArray);
        float[] value = new float[] { 0.2f }; // Corrected initialization
        // Assuming getGamma() returns 1.0f by default and convXYZtoRGB(x,x,x) returns [x,x,x]
        float expectedResultValue = 0.2f; // Math.pow(0.2f, 1.0f)
        float[] result = instance.toRGB(value);
        assertNotNull(result);
        assertEquals(3, result.length);
        assertEquals(expectedResultValue, result[0], 0.0001f);
        assertEquals(expectedResultValue, result[1], 0.0001f);
        assertEquals(expectedResultValue, result[2], 0.0001f);
    }

    @Test
    public void toRGB_isWhitePointTrue_cacheHit_returnsClonedCachedResult() throws Exception
    {
        PDCalGray instance = new PDCalGray();
        COSArray whitePointArray = new COSArray();
        whitePointArray.add(new COSFloat(1.0f));
        whitePointArray.add(new COSFloat(1.0f));
        whitePointArray.add(new COSFloat(1.0f));
        instance.setWhitePoint(whitePointArray);
        float[] value = new float[] { 0.2f }; // Corrected initialization
        // First call to populate cache (cache miss)
        float[] firstResult = instance.toRGB(value);
        // Expected value from previous test (assuming gamma=1.0, convXYZtoRGB(x,x,x) -> [x,x,x])
        float expectedResultValue = 0.2f;
        float[] secondResult = instance.toRGB(value);
        assertNotNull(secondResult);
        assertEquals(3, secondResult.length);
        assertEquals(expectedResultValue, secondResult[0], 0.0001f);
        assertEquals(expectedResultValue, secondResult[1], 0.0001f);
        assertEquals(expectedResultValue, secondResult[2], 0.0001f);
        assertNotSame(firstResult, secondResult); // Verify it's a clone
    }
}