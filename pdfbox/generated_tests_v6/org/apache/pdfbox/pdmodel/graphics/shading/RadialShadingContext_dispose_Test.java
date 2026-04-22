package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.graphics.shading.RadialShadingContext;

class RadialShadingContext_dispose_Test {

    @Test
    void disposeMethodResetsRadialShadingType() throws Exception {
        RadialShadingContext instance = new RadialShadingContext((InputStream) null, (String) null, new AffineTransform(), null, new Rectangle(0, 0, 100, 100));
        instance.dispose();
        Assertions.assertNull(instance.radialShadingType);
    }

    @Test
    void disposeMethodCallsSuperDispose() throws Exception {
        RadialShadingContext instance = new RadialShadingContext((InputStream) null, (String) null, new AffineTransform(), null, new Rectangle(0, 0, 100, 100));
        instance.dispose();
        // TODO: Verify that super.dispose() was called (requires additional context on superclass behavior)
    }

    @Test
    void disposeMethodHandlesMultipleCalls() throws Exception {
        RadialShadingContext instance = new RadialShadingContext((InputStream) null, (String) null, new AffineTransform(), null, new Rectangle(0, 0, 100, 100));
        instance.dispose();
        instance.dispose();
        // TODO: Verify that no exception is thrown during multiple calls to dispose()
    }
}