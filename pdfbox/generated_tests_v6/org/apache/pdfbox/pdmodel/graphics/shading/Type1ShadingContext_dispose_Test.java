package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.geom.AffineTransform;
import java.awt.image.ColorModel;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Type1ShadingContext_dispose_Test {

    private Type1ShadingContext receiver;

    @Test
    void disposeMethodResetsType1ShadingType() throws Exception {
        receiver = new Type1ShadingContext(new PDShadingType1(), (ColorModel) null, new AffineTransform(), new Matrix());
        receiver.dispose();
        Assertions.assertNull(receiver.type1ShadingType);
    }

    @Test
    void disposeMethodCallsSuperDispose() throws Exception {
        receiver = new Type1ShadingContext(new PDShadingType1(), (ColorModel) null, new AffineTransform(), new Matrix());
        receiver.dispose();
        // TODO: Add assertion to verify behavior of super.dispose(), as it is not directly accessible
    }
}