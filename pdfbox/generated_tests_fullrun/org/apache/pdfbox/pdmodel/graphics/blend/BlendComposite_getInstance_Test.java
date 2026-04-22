package org.apache.pdfbox.pdmodel.graphics.blend;

import java.awt.AlphaComposite;
import java.awt.Composite;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

// Assuming BlendMode and BlendComposite are in the same package and thus accessible without explicit import.
// This is necessary for compilation given the strict import rules.

public class BlendComposite_getInstance_Test {

    @Test
    @DisplayName("getInstanceThrowsExceptionWhenBlendModeIsNullAndAlphaIsNegative")
    void getInstanceThrowsExceptionWhenBlendModeIsNullAndAlphaIsNegative() throws Exception {
        // Setup:
        BlendMode blendMode = null;
        float constantAlpha = -0.5f;

        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> BlendComposite.getInstance(blendMode, constantAlpha));
    }

    @Test
    @DisplayName("getInstanceThrowsExceptionWhenBlendModeIsNullAndAlphaIsGreaterThanOne")
    void getInstanceThrowsExceptionWhenBlendModeIsNullAndAlphaIsGreaterThanOne() throws Exception {
        // Setup:
        BlendMode blendMode = null;
        float constantAlpha = 1.5f;

        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> BlendComposite.getInstance(blendMode, constantAlpha));
    }

    @Test
    @DisplayName("getInstanceThrowsExceptionWhenBlendModeIsNullAndAlphaIsWithinRange")
    void getInstanceThrowsExceptionWhenBlendModeIsNullAndAlphaIsWithinRange() throws Exception {
        // Setup:
        BlendMode blendMode = null;
        float constantAlpha = 0.5f;

        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> BlendComposite.getInstance(blendMode, constantAlpha));
    }
}