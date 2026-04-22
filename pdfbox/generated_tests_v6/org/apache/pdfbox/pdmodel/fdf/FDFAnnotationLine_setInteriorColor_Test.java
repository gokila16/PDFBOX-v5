package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationLine_setInteriorColor_Test {

    private final PDAnnotationLine annot = new PDAnnotationLine();

    @Test
    public void setInteriorColor_validColor_setsColorSuccessfully() throws Exception {
        Color color = Color.BLACK;
        COSArray array = new COSArray();
        array.setFloatArray(color.getRGBColorComponents(null));
        annot.setItem(COSName.IC, array);
        Assertions.assertEquals(array.toFloatArray(), annot.getItem(COSName.IC).toFloatArray());
    }

    @Test
    public void setInteriorColor_nullColor_doesNotSetColor() throws Exception {
        annot.setItem(COSName.IC, (COSArray) null);
        Assertions.assertNull(annot.getItem(COSName.IC));
    }

    @Test
    public void setInteriorColor_emptyColor_doesNotSetColor() throws Exception {
        Color color = new Color(0, 0, 0, 0); // fully transparent
        COSArray array = new COSArray();
        array.setFloatArray(color.getRGBColorComponents(null));
        annot.setItem(COSName.IC, array);
        Assertions.assertEquals(array.toFloatArray(), annot.getItem(COSName.IC).toFloatArray());
    }
}