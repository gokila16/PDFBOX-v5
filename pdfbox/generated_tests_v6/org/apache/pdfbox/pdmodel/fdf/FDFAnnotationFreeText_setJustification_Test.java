package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class FDFAnnotationFreeText_setJustification_Test {

    @Test
    public void testSetJustificationCentered() throws Exception {
        FDFAnnotationFreeText instance = new FDFAnnotationFreeText();
        instance.setJustification("centered");
        Assertions.assertEquals(1, instance.annot.getInt(COSName.Q));
    }

    @Test
    public void testSetJustificationRight() throws Exception {
        FDFAnnotationFreeText instance = new FDFAnnotationFreeText();
        instance.setJustification("right");
        Assertions.assertEquals(2, instance.annot.getInt(COSName.Q));
    }

    @Test
    public void testSetJustificationInvalid() throws Exception {
        FDFAnnotationFreeText instance = new FDFAnnotationFreeText();
        instance.setJustification("invalid");
        Assertions.assertEquals(0, instance.annot.getInt(COSName.Q));  // Assuming default is 0 for invalid input.
    }
}