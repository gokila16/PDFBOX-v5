package org.apache.pdfbox.pdmodel.graphics.color;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;

public class PDColor_toRGB_Test {

    @Test
    void toRGBThrowsNullPointerExceptionWhenColorSpaceIsNull() throws Exception {
        // Setup
        // The original test failed because the PDColor constructor itself threw a NullPointerException
        // when 'array' was null. To test the NullPointerException in toRGB() when colorSpace is null,
        // we need to provide a non-null (e.g., empty) COSArray to the constructor.
        org.apache.pdfbox.pdmodel.graphics.color.PDColor instance = new org.apache.pdfbox.pdmodel.graphics.color.PDColor(new COSArray(), (org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace)null);

        // Assertions
        Assertions.assertThrows(NullPointerException.class, () -> instance.toRGB());
    }
}