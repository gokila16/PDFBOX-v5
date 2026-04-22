package org.apache.pdfbox.pdmodel.graphics.blend;

import java.awt.AlphaComposite;
import java.awt.Composite;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;
import org.apache.pdfbox.pdmodel.graphics.blend.BlendMode; // Added import for BlendMode
import org.apache.pdfbox.pdmodel.graphics.blend.COSBase; // Added import for COSBase

public class BlendComposite_getInstance_Test {

    private static final Log LOG = LogFactory.getLog(BlendComposite_getInstance_Test.class);

    @Test
    public void testGetInstanceWithNormalBlendModeAndValidAlpha() throws Exception {
        BlendMode blendMode = BlendMode.NORMAL; 
        float constantAlpha = 0.5f;
        Composite composite = BlendComposite.getInstance(blendMode, constantAlpha);
        Assertions.assertNotNull(composite);
        Assertions.assertTrue(composite instanceof AlphaComposite);
    }

    @Test
    public void testGetInstanceWithCustomBlendModeAndClippedAlpha() throws Exception {
        BlendMode blendMode = BlendMode.getInstance((COSBase) null); 
        float constantAlpha = 1.5f;
        Composite composite = BlendComposite.getInstance(blendMode, constantAlpha);
        Assertions.assertNotNull(composite);
        Assertions.assertTrue(composite instanceof BlendComposite);
        // Additional assertions to verify the alpha value is clipped to 1 (if accessible).
    }

    @Test
    public void testGetInstanceWithNullBlendMode() throws Exception {
        BlendMode blendMode = null;
        float constantAlpha = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> BlendComposite.getInstance(blendMode, constantAlpha));
    }
}