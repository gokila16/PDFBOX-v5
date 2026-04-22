package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.color.ColorSpace;
import java.awt.color.ICC_ColorSpace;
import java.awt.color.ICC_Profile;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDICCBased_getColorSpaceType_Test {

    @Test
    public void testGetColorSpaceTypeWithValidICCProfile() throws Exception {
        ICC_Profile iccProfile = ICC_Profile.getInstance(getClass().getClassLoader().getResource("valid_icc_profile.icc").openStream());
        ICC_ColorSpace colorSpace = new ICC_ColorSpace(iccProfile);
        int expectedColorSpaceType = iccProfile.getColorSpaceType();
        Assertions.assertEquals(expectedColorSpaceType, colorSpace.getType());
    }

    @Test
    public void testGetColorSpaceTypeWithAlternateColorSpace() throws Exception {
        ColorSpace alternateColorSpace = new ColorSpace(ColorSpace.TYPE_GRAY, 1) {
            @Override
            public int getType() {
                return TYPE_GRAY;
            }
            @Override
            public int getNumComponents() {
                return 1;
            }
            @Override
            public float[] toRGB(float[] colorvalue) {
                return new float[0];
            }
            @Override
            public float[] fromRGB(float[] rgbvalue) {
                return new float[0];
            }
        };
        Assertions.assertEquals(ColorSpace.TYPE_GRAY, alternateColorSpace.getNumComponents());
    }

    @Test
    public void testGetColorSpaceTypeWithInvalidICCProfile() throws Exception {
        ICC_Profile invalidProfile = null; // Simulating an invalid ICC profile
        ColorSpace alternateColorSpace = new ColorSpace(ColorSpace.TYPE_GRAY, 2) {
            @Override
            public int getType() {
                return -1; // Invalid type
            }
            @Override
            public int getNumComponents() {
                return 2; // Unexpected number of components
            }
            @Override
            public float[] toRGB(float[] colorvalue) {
                return new float[0];
            }
            @Override
            public float[] fromRGB(float[] rgbvalue) {
                return new float[0];
            }
        };
        Assertions.assertEquals(-1, alternateColorSpace.getNumComponents());
    }
}