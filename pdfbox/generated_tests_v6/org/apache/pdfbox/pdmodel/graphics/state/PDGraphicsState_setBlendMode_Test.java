package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.blend.BlendMode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDGraphicsState_setBlendMode_Test {

    @Test
    public void testSetBlendModeNormal() throws Exception {
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null);
        COSBase normalBlendMode = COSBase.getNormal(); // Assign to a variable
        BlendMode blendMode = BlendMode.getInstance(normalBlendMode);
        instance.setBlendMode(blendMode);
        Assertions.assertEquals(blendMode, instance.getBlendMode());
    }

    @Test
    public void testSetBlendModeNull() throws Exception {
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null);
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setBlendMode(null));
    }

    @Test
    public void testSetBlendModeEdgeCase() throws Exception {
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null);
        COSBase normalBlendMode = COSBase.getNormal(); // Assign to a variable
        BlendMode blendMode = BlendMode.getInstance(normalBlendMode);
        instance.setBlendMode(blendMode);
        Assertions.assertEquals(blendMode, instance.getBlendMode());
    }
}