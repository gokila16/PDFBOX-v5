package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDCalGray;

class PDSeparation_setAlternateColorSpace_Test {

    @Test
    void setAlternateColorSpaceWithNull() throws Exception {
        // Setup:
        PDSeparation instance = new PDSeparation();
        PDColorSpace colorSpace = null;

        // Method calls:
        instance.setAlternateColorSpace(colorSpace);

        // Assertions:
        Assertions.assertEquals(null, instance.getAlternateColorSpace());
    }

    @Test
    void setAlternateColorSpaceWithNonNull() throws Exception {
        // Setup:
        PDSeparation instance = new PDSeparation();
        PDColorSpace colorSpace = new PDCalGray();

        // Method calls:
        instance.setAlternateColorSpace(colorSpace);

        // Assertions:
        Assertions.assertSame(colorSpace, instance.getAlternateColorSpace());
    }
}