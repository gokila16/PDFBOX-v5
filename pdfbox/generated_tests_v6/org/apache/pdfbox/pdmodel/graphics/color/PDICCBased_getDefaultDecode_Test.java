package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.color.ColorSpace;
import java.awt.color.ICC_ColorSpace;
import java.awt.color.ICC_Profile;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDICCBased_getDefaultDecode_Test {

    private class ClassName {
        private ColorSpace awtColorSpace;
        private ColorSpace alternateColorSpace;

        public ClassName(ColorSpace awtColorSpace, ColorSpace alternateColorSpace) {
            this.awtColorSpace = awtColorSpace;
            this.alternateColorSpace = alternateColorSpace;
        }

        public int getNumberOfComponents() {
            return awtColorSpace != null ? awtColorSpace.getNumComponents() : alternateColorSpace.getNumComponents();
        }

        public float[] getDefaultDecode(int bitsPerComponent) {
            if (awtColorSpace != null) {
                int n = getNumberOfComponents();
                float[] decode = new float[n * 2];
                for (int i = 0; i < n; i++) {
                    decode[i * 2] = awtColorSpace.getMinValue(i);
                    decode[i * 2 + 1] = awtColorSpace.getMaxValue(i);
                }
                return decode;
            } else {
                return alternateColorSpace.getDefaultComponents();
            }
        }
    }

    @Test
    public void happyPathTest() throws Exception {
        ColorSpace awtColorSpace = new ICC_ColorSpace(new ICC_Profile(new byte[0])); // Provide a valid byte array
        int bitsPerComponent = 8; // Example value
        ClassName instance = new ClassName(awtColorSpace, null);
        float[] expectedDecodeValues = new float[] { awtColorSpace.getMinValue(0), awtColorSpace.getMaxValue(0) }; // Example expected values
        float[] decode = instance.getDefaultDecode(bitsPerComponent);
        Assertions.assertArrayEquals(expectedDecodeValues, decode);
    }

    @Test
    public void alternateColorSpaceTest() throws Exception {
        ColorSpace alternateColorSpace = new ICC_ColorSpace(new ICC_Profile(new byte[0])); // Provide a valid byte array
        int bitsPerComponent = 8; // Example value
        ClassName instance = new ClassName(null, alternateColorSpace);
        float[] expectedDecodeValuesFromAlternate = new float[] { alternateColorSpace.getMinValue(0), alternateColorSpace.getMaxValue(0) }; // Example expected values
        float[] decode = instance.getDefaultDecode(bitsPerComponent);
        Assertions.assertArrayEquals(expectedDecodeValuesFromAlternate, decode);
    }

    @Test
    public void nullAwtColorSpaceTest() throws Exception {
        ClassName instance = new ClassName(null, null);
        int bitsPerComponent = 8; // Example value
        Assertions.assertThrows(NullPointerException.class, () -> instance.getDefaultDecode(bitsPerComponent));
    }
}