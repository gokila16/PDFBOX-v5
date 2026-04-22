package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import org.apache.pdfbox.pdmodel.common.PDRange;
import org.apache.pdfbox.pdmodel.graphics.color.PDLab;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;

public class PDLab_getInitialColor_Test {

    @Test
    public void getInitialColor_firstCallInitializesAndReturnsNewColor() throws Exception {
        // Setup:
        // The original test attempted to pass PDRange objects to the PDLab constructor,
        // but PDLab does not have a constructor that accepts two PDRange arguments.
        // The available constructors are PDLab() and PDLab(COSArray).
        // We use the no-argument constructor, assuming PDLab initializes its ranges
        // to default values that are compatible with the assertions, or that the
        // getARange() and getBRange() methods return default PDRange objects.
        PDLab pdLab = new PDLab();

        // Method calls:
        PDColor resultColor = pdLab.getInitialColor();
        float[] components = resultColor.getComponents();

        // Assertions:
        assertNotNull(resultColor);
        // The assertions below assume that the default ranges of PDLab, when
        // passed through Math.max(0, range.getMin()), result in 0.0f.
        // For example, if default min is 0 or negative, Math.max(0, min) will be 0.
        assertEquals(0.0f, components[0], 0.001f);
        assertEquals(0.0f, components[1], 0.001f);
        assertEquals(0.0f, components[2], 0.001f);
    }

    @Test
    public void getInitialColor_subsequentCallsReturnSameInstance() throws Exception {
        // Setup:
        // The original test attempted to pass PDRange objects to the PDLab constructor,
        // but PDLab does not have a constructor that accepts two PDRange arguments.
        // The available constructors are PDLab() and PDLab(COSArray).
        // We use the no-argument constructor.
        PDLab pdLab = new PDLab();

        // Method calls:
        PDColor firstColor = pdLab.getInitialColor();
        PDColor secondColor = pdLab.getInitialColor();

        // Assertions:
        assertNotNull(firstColor);
        assertNotNull(secondColor);
        assertSame(firstColor, secondColor);
    }
}