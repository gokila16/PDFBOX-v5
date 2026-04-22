package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationCaret_setSymbol_Test {

    @Test
    public void setSymbol_happyPath() throws Exception {
        FDFAnnotationCaret instance = new FDFAnnotationCaret();
        instance.setSymbol("paragraph");
        Assertions.assertEquals("P", instance.getSymbol());
    }

    @Test
    public void setSymbol_defaultValue() throws Exception {
        FDFAnnotationCaret instance = new FDFAnnotationCaret();
        instance.setSymbol("invalidSymbol");
        Assertions.assertEquals("None", instance.getSymbol());
    }

    @Test
    public void setSymbol_nullInput() throws Exception {
        FDFAnnotationCaret instance = new FDFAnnotationCaret();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setSymbol((String) null));
    }
}