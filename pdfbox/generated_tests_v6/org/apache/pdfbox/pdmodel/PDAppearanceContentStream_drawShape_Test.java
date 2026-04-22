package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAppearanceContentStream_drawShape_Test {

    @Test
    public void drawShapeWithStrokeAndFill() throws IOException {
        PDAppearanceStream appearance = (PDAppearanceStream) null; // Create a variable for appearance
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        Assertions.assertDoesNotThrow(() -> instance.drawShape(1.0f, true, true));
    }

    @Test
    public void drawShapeWithStrokeOnly() throws IOException {
        PDAppearanceStream appearance = (PDAppearanceStream) null; // Create a variable for appearance
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        Assertions.assertDoesNotThrow(() -> instance.drawShape(1.0f, true, false));
    }

    @Test
    public void drawShapeWithFillOnly() throws IOException {
        PDAppearanceStream appearance = (PDAppearanceStream) null; // Create a variable for appearance
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        Assertions.assertDoesNotThrow(() -> instance.drawShape(1.0f, false, true));
    }

    @Test
    public void drawShapeWithNoStrokeAndNoFill() throws IOException {
        PDAppearanceStream appearance = (PDAppearanceStream) null; // Create a variable for appearance
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        Assertions.assertDoesNotThrow(() -> instance.drawShape(0.0f, false, false));
    }
}