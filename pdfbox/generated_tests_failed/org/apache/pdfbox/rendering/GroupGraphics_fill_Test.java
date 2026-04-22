package org.apache.pdfbox.rendering;

import java.awt.Rectangle;
import java.awt.Shape;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GroupGraphics_fill_Test {

    @Test
    void fillsShapeSuccessfully() throws Exception {
        // TODO: receiver could not be resolved — do not guess construction code.
        Shape s = new Rectangle(0, 0, 100, 100);
        Assertions.assertDoesNotThrow(() -> GroupGraphics.fill(s));
    }

    @Test
    void throwsNullPointerExceptionWhenShapeIsNull() {
        // TODO: receiver could not be resolved — do not guess construction code.
        Shape s = (Shape) null;
        Assertions.assertThrows(NullPointerException.class, () -> GroupGraphics.fill(s));
    }
}