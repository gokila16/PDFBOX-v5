package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDColor_toCOSArray_Test {

    @Test
    public void happyPathTest() throws IOException {
        PDColor instance = new PDColor((COSArray) null, (PDColorSpace) null);
        float[] components = new float[]{0.5f, 0.5f, 0.5f}; // Example color components
        String patternName = "PatternName"; // Example pattern name
        instance.setFloatArray(components); // Corrected method to set components
        instance.setString(3, patternName); // Corrected method to set pattern name
        COSArray resultArray = instance.toCOSArray();
        Assertions.assertNotNull(resultArray);
        Assertions.assertArrayEquals(components, resultArray.toFloatArray());
        Assertions.assertEquals(patternName, resultArray.getString(3, null)); // Assuming pattern name is at index 3
    }

    @Test
    public void edgeCaseTestWithNullPatternName() throws IOException {
        PDColor instance = new PDColor((COSArray) null, (PDColorSpace) null);
        float[] components = new float[]{0.2f, 0.4f, 0.6f}; // Example color components
        instance.setFloatArray(components); // Corrected method to set components
        instance.setString(3, null); // Setting pattern name to null
        COSArray resultArray = instance.toCOSArray();
        Assertions.assertNotNull(resultArray);
        Assertions.assertArrayEquals(components, resultArray.toFloatArray());
        Assertions.assertEquals(null, resultArray.getString(3, null)); // Assuming pattern name is at index 3
    }

    @Test
    public void nullInputTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> new PDColor((COSArray) null, (PDColorSpace) null));
    }
}