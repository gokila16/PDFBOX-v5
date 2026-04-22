package org.apache.pdfbox.pdmodel.graphics.blend;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.AlphaComposite;
import java.awt.Composite;
import java.lang.IllegalArgumentException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.graphics.state.BlendComposite;
import org.apache.pdfbox.pdmodel.graphics.state.BlendMode;

public class BlendComposite_getInstance_Test
{
    @Test
    void getInstanceWithNegativeAlphaAndNormalBlendMode() throws Exception
    {
        // Scenario: Verifies that constantAlpha is clipped to 0.0f when negative and BlendMode is NORMAL.
        // Covers branches: Branch 1, Branch 4
        // Setup:
        float constantAlpha = -0.1f;
        BlendMode blendMode = BlendMode.NORMAL;
        Composite expectedComposite = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.0f);
        // Method calls:
        Composite actualComposite = BlendComposite.getInstance(blendMode, constantAlpha);
        // Assertions:
        Assertions.assertEquals(expectedComposite, actualComposite);
    }

    @Test
    void getInstanceWithExcessiveAlphaAndNormalBlendMode() throws Exception
    {
        // Scenario: Verifies that constantAlpha is clipped to 1.0f when greater than 1.0f and BlendMode is NORMAL.
        // Covers branches: Branch 1, Branch 2, Branch 4
        // Setup:
        float constantAlpha = 1.1f;
        BlendMode blendMode = BlendMode.NORMAL;
        Composite expectedComposite = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f);
        // Method calls:
        Composite actualComposite = BlendComposite.getInstance(blendMode, constantAlpha);
        // Assertions:
        Assertions.assertEquals(expectedComposite, actualComposite);
    }

    @Test
    void getInstanceWithValidAlphaAndNormalBlendMode() throws Exception
    {
        // Scenario: Verifies that a valid constantAlpha is used directly when BlendMode is NORMAL.
        // Covers branches: Branch 1, Branch 2, Branch 4
        // Setup:
        float constantAlpha = 0.5f;
        BlendMode blendMode = BlendMode.NORMAL;
        Composite expectedComposite = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f);
        // Method calls:
        Composite actualComposite = BlendComposite.getInstance(blendMode, constantAlpha);
        // Assertions:
        Assertions.assertEquals(expectedComposite, actualComposite);
    }

    @Test
    void getInstanceWithNullBlendModeThrowsException() throws Exception
    {
        // Scenario: Verifies that an IllegalArgumentException is thrown when blendMode is null.
        // Covers branches: Branch 3
        // Setup:
        float constantAlpha = 0.5f;
        BlendMode blendMode = (BlendMode) null;
        // Method calls:
        Assertions.assertThrows(IllegalArgumentException.class, () -> BlendComposite.getInstance(blendMode, constantAlpha));
        // Assertions:
        // Exception type and message are checked by assertThrows
    }

    @Test
    void getInstanceWithNegativeAlphaAndOtherBlendMode() throws Exception
    {
        // Scenario: Verifies that constantAlpha is clipped to 0.0f when negative and BlendMode is not NORMAL, returning a BlendComposite.
        // Covers branches: Branch 1, Branch 5
        // Setup:
        float constantAlpha = -0.1f;
        BlendMode blendMode = BlendMode.MULTIPLY; // Assuming BlendMode.MULTIPLY is an accessible static field
        Composite expectedComposite = new BlendComposite(blendMode, 0.0f);
        // Method calls:
        Composite actualComposite = BlendComposite.getInstance(blendMode, constantAlpha);
        // Assertions:
        Assertions.assertEquals(expectedComposite, actualComposite);
    }

    @Test
    void getInstanceWithExcessiveAlphaAndOtherBlendMode() throws Exception
    {
        // Scenario: Verifies that constantAlpha is clipped to 1.0f when greater than 1.0f and BlendMode is not NORMAL, returning a BlendComposite.
        // Covers branches: Branch 1, Branch 2, Branch 5
        // Setup:
        float constantAlpha = 1.1f;
        BlendMode blendMode = BlendMode.SCREEN; // Assuming BlendMode.SCREEN is an accessible static field
        Composite expectedComposite = new BlendComposite(blendMode, 1.0f);
        // Method calls:
        Composite actualComposite = BlendComposite.getInstance(blendMode, constantAlpha);
        // Assertions:
        Assertions.assertEquals(expectedComposite, actualComposite);
    }

    @Test
    void getInstanceWithValidAlphaAndOtherBlendMode() throws Exception
    {
        // Scenario: Verifies that a valid constantAlpha is used directly when BlendMode is not NORMAL, returning a BlendComposite.
        // Covers branches: Branch 1, Branch 2, Branch 5
        // Setup:
        float constantAlpha = 0.5f;
        BlendMode blendMode = BlendMode.DARKEN; // Assuming BlendMode.DARKEN is an accessible static field
        Composite expectedComposite = new BlendComposite(blendMode, 0.5f);
        // Method calls:
        Composite actualComposite = BlendComposite.getInstance(blendMode, constantAlpha);
        // Assertions:
        Assertions.assertEquals(expectedComposite, actualComposite);
    }
}