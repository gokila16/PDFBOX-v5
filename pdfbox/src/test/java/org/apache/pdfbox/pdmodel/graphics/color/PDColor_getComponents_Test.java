package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;

public class PDColor_getComponents_Test {

    @Test
    public void getComponentsWithNullColorSpace() throws Exception {
        // Setup:
        PDColor instance = new PDColor(new COSArray(), (PDColorSpace) null);

        // Method calls:
        float[] result = instance.getComponents();

        // Assertions:
        // Assuming PDColor initializes its internal 'components' array to an empty float array
        // when the constructor is called with a null COSArray.
        assertArrayEquals(new float[]{}, result);
    }
}