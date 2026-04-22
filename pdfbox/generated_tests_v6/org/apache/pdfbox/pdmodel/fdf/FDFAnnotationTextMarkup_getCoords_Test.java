package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFAnnotationTextMarkup_getCoords_Test {

    @Test
    public void happyPathGetCoords() throws Exception {
        FDFAnnotationTextMarkup instance = new FDFAnnotationHighlight();
        COSArray quadPoints = new COSArray();
        quadPoints.setFloatArray(new float[]{1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f, 7.0f, 8.0f});
        instance.setCoords(quadPoints.toFloatArray());
        float[] result = instance.getCoords();
        Assertions.assertArrayEquals(new float[]{1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f, 7.0f, 8.0f}, result);
    }

    @Test
    public void nullQuadPointsGetCoords() throws Exception {
        FDFAnnotationTextMarkup instance = new FDFAnnotationHighlight();
        float[] result = instance.getCoords();
        Assertions.assertNull(result);
    }

    @Test
    public void edgeCaseEmptyQuadPoints() throws Exception {
        FDFAnnotationTextMarkup instance = new FDFAnnotationHighlight();
        COSArray quadPoints = new COSArray();
        instance.setCoords(quadPoints.toFloatArray());
        float[] result = instance.getCoords();
        Assertions.assertArrayEquals(new float[]{}, result);
    }
}