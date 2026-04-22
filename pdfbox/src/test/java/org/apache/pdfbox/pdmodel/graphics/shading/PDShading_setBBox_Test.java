package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions; // Changed to import Assertions class directly
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.apache.pdfbox.cos.COSDictionary;

public class PDShading_setBBox_Test {

    @Test
    public void setBBoxWithNull() throws Exception {
        // Setup:
        // PDShading is an abstract class and cannot be instantiated directly.
        // We create an anonymous subclass to instantiate it, calling its protected constructor.
        PDShading instance = new PDShading(new COSDictionary()) {};
        PDRectangle newBBox = null;

        // Method calls:
        instance.setBBox((PDRectangle) newBBox);

        // Assertions:
        Assertions.assertNull(instance.getBBox()); // Changed to use Assertions.assertNull
    }

    @Test
    public void setBBoxWithValidPDRectangle() throws Exception {
        // Setup:
        // PDShading is an abstract class and cannot be instantiated directly.
        // We create an anonymous subclass to instantiate it, calling its protected constructor.
        PDShading instance = new PDShading(new COSDictionary()) {};
        PDRectangle newBBox = new PDRectangle();

        // Method calls:
        instance.setBBox(newBBox);

        // Assertions:
        Assertions.assertSame(newBBox, instance.getBBox()); // Changed to use Assertions.assertSame
    }
}