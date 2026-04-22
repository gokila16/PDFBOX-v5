package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceContentStream;

public class PDAppearanceContentStream_drawShape_Test
{
    @Test
    public void drawShape_fillAndStroke_whenLineWidthIsSufficientAndBothAreTrue() throws IOException
    {
        // Setup:
        PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream) null);
        float lineWidth = 1.0f;
        boolean hasStroke = true;
        boolean hasFill = true;

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.drawShape(lineWidth, hasStroke, hasFill));
    }

    @Test
    public void drawShape_strokeOnly_whenLineWidthIsSufficientAndOnlyHasStrokeIsTrue() throws IOException
    {
        // Setup:
        PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream) null);
        float lineWidth = 1.0f;
        boolean hasStroke = true;
        boolean hasFill = false;

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.drawShape(lineWidth, hasStroke, hasFill));
    }

    @Test
    public void drawShape_fillOnly_whenLineWidthIsSufficientAndOnlyHasFillIsTrue() throws IOException
    {
        // Setup:
        PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream) null);
        float lineWidth = 1.0f;
        boolean hasStroke = false;
        boolean hasFill = true;

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.drawShape(lineWidth, hasStroke, hasFill));
    }

    @Test
    public void drawShape_endPath_whenLineWidthIsSufficientAndNeitherHasStrokeNorHasFillIsTrue() throws IOException
    {
        // Setup:
        PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream) null);
        float lineWidth = 1.0f;
        boolean hasStroke = false;
        boolean hasFill = false;

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.drawShape(lineWidth, hasStroke, hasFill));
    }

    @Test
    public void drawShape_fillOnly_whenLineWidthIsTooSmallButHasFillIsTrue() throws IOException
    {
        // Setup:
        PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream) null);
        float lineWidth = 0.0f;
        boolean hasStroke = true;
        boolean hasFill = true;

        // Assertions:
        Assertions.assertDoesNotThrow(()
 -> instance.drawShape(lineWidth, hasStroke, hasFill));
    }

    @Test
    public void drawShape_endPath_whenLineWidthIsTooSmallAndOnlyHasStrokeIsTrue() throws IOException
    {
        // Setup:
        PDAppearanceContentStream instance = new PDAppearanceContentStream((PDAppearanceStream) null);
        float lineWidth = 0.0f;
        boolean hasStroke = true;
        boolean hasFill = false;

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.drawShape(lineWidth, hasStroke, hasFill));
    }
}