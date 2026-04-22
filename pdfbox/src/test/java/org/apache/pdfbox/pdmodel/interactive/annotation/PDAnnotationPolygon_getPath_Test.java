package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationPolygon;

public class PDAnnotationPolygon_getPath_Test {

    @Test
    void getPathReturnsNullWhenPathEntryIsMissing() throws Exception {
        // Setup: PDAnnotationPolygon instance = new PDAnnotationPolygon();
        PDAnnotationPolygon instance = new PDAnnotationPolygon();

        // Method calls: float[][] result = instance.getPath();
        float[][] result = instance.getPath();

        // Assertions: assertEquals(null, result);
        assertEquals(null, result);
    }
}