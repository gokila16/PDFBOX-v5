package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import java.util.Arrays;

public class FDFAnnotationTextMarkup_getCoords_Test {

    @Test
    void getCoordsReturnsExpectedArrayWhenQuadPointsExist() throws Exception {
        // Setup
        FDFAnnotationTextMarkup instance = new FDFAnnotationHighlight();
        float[] expectedCoords = {10.0f, 20.0f, 30.0f, 40.0f, 50.0f, 60.0f, 70.0f, 80.0f};
        instance.setCoords(expectedCoords);

        // Method calls
        float[] actualCoords = instance.getCoords();

        // Assertions
        assertArrayEquals(expectedCoords, actualCoords);
    }

    @Test
    void getCoordsReturnsNullWhenQuadPointsAreMissing() throws Exception {
        // Setup
        FDFAnnotationTextMarkup instance = new FDFAnnotationHighlight();
        // No call to setCoords, so QUADPOINTS should be missing or null initially.

        // Method calls
        float[] actualCoords = instance.getCoords();

        // Assertions
        assertNull(actualCoords);
    }
}