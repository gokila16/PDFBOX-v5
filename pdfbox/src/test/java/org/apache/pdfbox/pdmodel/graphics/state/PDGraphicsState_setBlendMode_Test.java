package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertSame;
import org.apache.pdfbox.pdmodel.graphics.blend.BlendMode;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDGraphicsState_setBlendMode_Test {

    @Test
    public void setBlendModeWithNullThrowsIllegalArgumentException() throws Exception {
        PDGraphicsState instance = new PDGraphicsState(PDRectangle.A4);
        assertThrows(IllegalArgumentException.class, () -> instance.setBlendMode((BlendMode) null));
    }

    @Test
    public void setBlendModeWithValidBlendMode() throws Exception {
        PDGraphicsState instance = new PDGraphicsState(PDRectangle.A4);
        BlendMode blendMode = BlendMode.NORMAL; // Using BlendMode.NORMAL as per real usage examples
        instance.setBlendMode(blendMode);
        BlendMode actualBlendMode = instance.getBlendMode(); // Assuming a public getter exists for verification
        assertSame(blendMode, actualBlendMode);
    }
}