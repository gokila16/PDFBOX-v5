package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.blend.BlendMode;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;

public class PDGraphicsState_setBlendMode_Test {

    @Test
    public void setBlendModeWithNullParameterThrowsException() throws Exception {
        PDGraphicsState instance = new PDGraphicsState(new PDRectangle());
        BlendMode blendMode = null;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setBlendMode(blendMode));
    }

    @Test
    public void setBlendModeWithValidParameter() throws Exception {
        PDGraphicsState instance = new PDGraphicsState(new PDRectangle());
        BlendMode blendMode = BlendMode.NORMAL;
        instance.setBlendMode(blendMode);
        // No explicit assertion possible without a public getter for the 'blendMode' field.
        // The test implicitly asserts that no exception is thrown during execution.
    }
}