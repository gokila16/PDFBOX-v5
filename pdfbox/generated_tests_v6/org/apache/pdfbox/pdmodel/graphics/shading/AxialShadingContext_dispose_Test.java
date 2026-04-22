package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.graphics.shading.AxialShadingContext;

class AxialShadingContext_dispose_Test {

    @Test
    void disposeHappyPath() throws Exception {
        AxialShadingContext instance = new AxialShadingContext(null, null, new AffineTransform(), null, new Rectangle(0, 0, 100, 100));
        instance.dispose();
        Assertions.assertNull(instance.getAxialShadingType());
    }

    @Test
    void disposeMultipleCalls() throws Exception {
        AxialShadingContext instance = new AxialShadingContext(null, null, new AffineTransform(), null, new Rectangle(0, 0, 100, 100));
        instance.dispose();
        instance.dispose();
        Assertions.assertNull(instance.getAxialShadingType());
    }

    @Test
    void disposeWithNullContext() throws Exception {
        AxialShadingContext instance = new AxialShadingContext(null, null, new AffineTransform(), null, new Rectangle(0, 0, 100, 100));
        Assertions.assertThrows(NullPointerException.class, () -> instance.dispose());
    }
}