package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class FDFAnnotationLine_setEndPointEndingStyle_Test {

    private PDAnnotationLine instance;

    @BeforeEach
    public void setUp() {
        instance = new PDAnnotationLine();
    }

    @Test
    public void setEndPointEndingStyle_happyPath() throws Exception {
        String style = "test";
        instance.setEndPointEndingStyle(style);
        Assertions.assertEquals("test", instance.getEndPointEndingStyle());
    }

    @Test
    public void setEndPointEndingStyle_nullInput() throws Exception {
        instance.setEndPointEndingStyle(null);
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }

    @Test
    public void setEndPointEndingStyle_emptyString() throws Exception {
        String style = "";
        instance.setEndPointEndingStyle(style);
        Assertions.assertEquals(PDAnnotationLine.LE_NONE, instance.getEndPointEndingStyle());
    }
}