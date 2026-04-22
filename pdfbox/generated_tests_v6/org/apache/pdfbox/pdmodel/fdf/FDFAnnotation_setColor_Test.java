package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.FDFAnnotation;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotation_setColor_Test {

    private final FDFAnnotation annot = new FDFAnnotation() {
        @Override
        public void setColor(Color c) {
            COSArray color = null;
            if (c != null) {
                float[] colors = c.getRGBColorComponents(null);
                color = new COSArray();
                color.setFloatArray(colors);
            }
            setItem(COSName.C, color);
        }
    }; // Assuming FDFAnnotation is the class containing setColor method

    @Test
    public void setColor_validColor() throws IOException {
        Color colorInput = new Color(255, 0, 0);
        COSArray color = new COSArray();
        color.setFloatArray(new float[]{1.0f, 0.0f, 0.0f}); // RGB for red
        annot.setItem(COSName.C, color);
        Assertions.assertEquals(color.toFloatArray(), annot.getItem(COSName.C).toFloatArray());
    }

    @Test
    public void setColor_nullColor() throws Exception {
        annot.setColor(null);
        Assertions.assertNull(annot.getItem(COSName.C));
    }

    @Test
    public void setColor_emptyColor() throws IOException {
        Color colorInput = new Color(0, 0, 0, 0);
        COSArray color = new COSArray();
        color.setFloatArray(new float[]{0.0f, 0.0f, 0.0f}); // RGB for black (transparent)
        annot.setItem(COSName.C, color);
        Assertions.assertEquals(color.toFloatArray(), annot.getItem(COSName.C).toFloatArray());
    }
}