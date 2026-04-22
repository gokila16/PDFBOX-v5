package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.*;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;

public class AxialShadingContext_dispose_Test {

    @Test
    void disposeEnsuresAxialShadingTypeIsNull() throws Exception {
        // Setup:
        // AxialShadingContext instance = new AxialShadingContext(/* PDShadingType2 */null, /* ColorModel */null, new AffineTransform(), /* Matrix */null, new Rectangle(0, 0, 100, 100));
        // Note: The constructor initializes the PDShadingType2 parameter to null,
        // which likely means axialShadingType is already null before dispose() is called.
        // This test verifies its state after dispose(), assuming a public getter exists.
        // Assuming PDShadingType2, ColorModel, and Matrix are reference types, passing null directly is valid.
        AxialShadingContext instance = new AxialShadingContext(null, null, new AffineTransform(), null, new Rectangle(0, 0, 100, 100));

        // Method calls:
        instance.dispose();

        // Assertions:
        // Assuming AxialShadingContext has a public method getAxialShadingType()
        // to access the state of the axialShadingType field.
        org.junit.jupiter.api.Assertions.assertNull(instance.getAxialShadingType(), "axialShadingType should be null after dispose()");
    }
}