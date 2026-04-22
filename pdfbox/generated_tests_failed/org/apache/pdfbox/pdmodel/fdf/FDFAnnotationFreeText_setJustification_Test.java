package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.cos.COSName;

class FDFAnnotationFreeText_setJustification_Test {

    @Test
    void setJustificationCentered() throws Exception {
        FDFAnnotationFreeText instance = new FDFAnnotationFreeText();
        instance.setJustification("centered");
        assertEquals(1, instance.getJustification());
    }

    @Test
    void setJustificationRight() throws Exception {
        FDFAnnotationFreeText instance = new FDFAnnotationFreeText();
        instance.setJustification("right");
        assertEquals(2, instance.getJustification());
    }

    @Test
    void setJustificationDefault() throws Exception {
        FDFAnnotationFreeText instance = new FDFAnnotationFreeText();
        instance.setJustification("left");
        assertEquals(0, instance.getJustification());
    }

    @Test
    void setJustificationNull() throws Exception {
        FDFAnnotationFreeText instance = new FDFAnnotationFreeText();
        instance.setJustification((String) null);
        assertEquals(0, instance.getJustification());
    }

    @Test
    void setJustificationEmptyString() throws Exception {
        FDFAnnotationFreeText instance = new FDFAnnotationFreeText();
        instance.setJustification("");
        assertEquals(0, instance.getJustification());
    }
}