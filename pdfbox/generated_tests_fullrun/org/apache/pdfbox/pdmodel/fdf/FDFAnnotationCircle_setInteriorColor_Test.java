package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import java.awt.Color;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationCircle_setInteriorColor_Test {

    @Test
    public void setInteriorColorWithNonNullColor() throws Exception {
        // Setup: FDFAnnotationCircle instance = new FDFAnnotationCircle();
        FDFAnnotationCircle instance = new FDFAnnotationCircle();
        Color color = Color.BLACK;

        // Method calls: instance.setInteriorColor(color);
        instance.setInteriorColor(color);

        // Assertions: // No exception is thrown, indicating successful execution.
        // JUnit 5 test passes if no exception is thrown.
    }

    @Test
    public void setInteriorColorWithNullColor() throws Exception {
        // Setup: FDFAnnotationCircle instance = new FDFAnnotationCircle();
        FDFAnnotationCircle instance = new FDFAnnotationCircle();
        Color color = null;

        // Method calls: instance.setInteriorColor(color);
        instance.setInteriorColor(color);

        // Assertions: // No exception is thrown, indicating successful execution.
        // JUnit 5 test passes if no exception is thrown.
    }
}