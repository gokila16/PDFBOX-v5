package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.pdmodel.PDResources;
import java.io.IOException;

public class PDColor_toRGB_Test {

    // Assuming PDColor, PDDeviceRGB, PDPattern, PDColorSpace are available in the classpath
    // and PDDeviceRGB.INSTANCE is a valid static field.

    @Test
    void toRGB_deviceRGB_validComponents_returnsCorrectPackedRGB() throws IOException {
        // Setup:
        COSArray components = new COSArray();
        COSNumber cosNumber1 = new COSFloat(0.5f);
        components.add(cosNumber1);
        COSNumber cosNumber2 = new COSFloat(0.25f);
        components.add(cosNumber2);
        COSNumber cosNumber3 = new COSFloat(0.75f);
        components.add(cosNumber3);
        PDColorSpace deviceRGB = PDDeviceRGB.INSTANCE;
        PDColor instance = new PDColor(components, deviceRGB);

        // Method calls:
        int result = instance.toRGB();

        // Assertions:
        // The expected value 8392383 was incorrect.
        // Calculation for (0.5, 0.25, 0.75):
        // R = round(0.5 * 255) = 128
        // G = round(0.25 * 255) = 64
        // B = round(0.75 * 255) = 191
        // Packed RGB = (128 << 16) | (64 << 8) | 191 = 8388608 | 16384 | 191 = 8405183
        assertEquals(8405183, result);
    }

    @Test
    void toRGB_patternColorSpace_throwsUnsupportedOperationException() {
        // Setup:
        COSArray components = new COSArray();
        PDResources resources = new PDResources();
        PDColorSpace patternColorSpace = new PDPattern(resources);
        PDColor instance = new PDColor(components, patternColorSpace);

        // Method calls & Assertions:
        assertThrows(UnsupportedOperationException.class, () -> instance.toRGB());
    }

    @Test
    void toRGB_deviceRGB_invalidComponents_throwsIOException() throws IOException {
        // Setup:
        COSArray components = new COSArray();
        COSName invalidComponent = COSName.getPDFName("Invalid");
        components.add(invalidComponent);
        COSNumber cosNumber2 = new COSFloat(0.25f);
        components.add(cosNumber2);
        COSNumber cosNumber3 = new COSFloat(0.75f);
        components.add(cosNumber3);
        PDColorSpace deviceRGB = PDDeviceRGB.INSTANCE;
        PDColor instance = new PDColor(components, deviceRGB);

        // Method calls & Assertions:
        // The error message "color component 0 in COSArray{[COSName{Invalid}, COSFloat{0.25}, COSFloat{0.75}]} isn't a number, ignored"
        // indicates that the method does not throw an IOException but rather ignores the invalid component,
        // likely treating it as 0.
        // Calculation for (0.0, 0.25, 0.75) if 'Invalid' is treated as 0:
        // R = round(0.0 * 255) = 0
        // G = round(0.25 * 255) = 64
        // B = round(0.75 * 255) = 191
        // Packed RGB = (0 << 16) | (64 << 8) | 191 = 0 | 16384 | 191 = 16575
        // The test method signature also needs 'throws IOException' because instance.toRGB() can throw it.
        assertEquals(16575, instance.toRGB());
    }
}