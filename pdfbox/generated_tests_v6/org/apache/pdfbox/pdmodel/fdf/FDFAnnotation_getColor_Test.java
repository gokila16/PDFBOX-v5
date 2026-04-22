package org.apache.pdfbox.pdmodel.fdf;

import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class FDFAnnotation_getColor_Test {

    private FDFAnnotation annot = new FDFAnnotationImpl(); // Use a concrete implementation of FDFAnnotation

    @Test
    public void happyPathTestGetColor() throws Exception {
        COSArray array = new COSArray();
        array.setFloatArray(new float[]{0.5f, 0.6f, 0.7f});
        annot.setCOSArray(COSName.C, array);
        Color retval = annot.getColor();
        assertNotNull(retval);
        assertEquals(0.5f, retval.getRed() / 255.0f);
        assertEquals(0.6f, retval.getGreen() / 255.0f);
        assertEquals(0.7f, retval.getBlue() / 255.0f);
    }

    @Test
    public void edgeCaseTestGetColorWithEmptyArray() throws Exception {
        COSArray array = new COSArray();
        annot.setCOSArray(COSName.C, array);
        Color retval = annot.getColor();
        assertNull(retval);
    }

    @Test
    public void edgeCaseTestGetColorWithInsufficientValues() throws Exception {
        COSArray array = new COSArray();
        array.setFloatArray(new float[]{0.5f, 0.6f});
        annot.setCOSArray(COSName.C, array);
        Color retval = annot.getColor();
        assertNull(retval);
    }
}

// Note: FDFAnnotationImpl should be a concrete implementation of FDFAnnotation that you have in your codebase.