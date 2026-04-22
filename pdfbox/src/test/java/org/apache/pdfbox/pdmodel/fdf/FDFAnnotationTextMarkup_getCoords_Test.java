package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;

public class FDFAnnotationTextMarkup_getCoords_Test {

    // ASSUMPTION: FDFAnnotationHighlight is a concrete subclass of FDFAnnotationTextMarkup
    // and has a constructor FDFAnnotationHighlight(COSDictionary annotDictionary).
    // This class is not provided, but its existence and constructor are assumed as per the test plan.
    // For compilation purposes, a dummy class might be needed if this were a standalone file,
    // but in a real project, these classes would be available.
    // For the purpose of generating the test class, we proceed with the assumption.

    // Dummy FDFAnnotationHighlight and FDFAnnotationTextMarkup for compilation if needed,
    // but per rule 5, we should NOT define classes. So, these are just mental notes.
    /*
    static class FDFAnnotationTextMarkup {
        protected COSDictionary annot;

        public FDFAnnotationTextMarkup(COSDictionary annot) {
            this.annot = annot;
        }

        public float[] getCoords() {
            COSArray quadPoints = (COSArray) annot.getCOSObject(COSName.QUADPOINTS);
            if (quadPoints != null) {
                return quadPoints.toFloatArray();
            } else {
                return null;
            }
        }
    }

    static class FDFAnnotationHighlight extends FDFAnnotationTextMarkup {
        public FDFAnnotationHighlight(COSDictionary annotDictionary) {
            super(annotDictionary);
        }
    }
    */

    @Test
    void getCoordsReturnsFloatArrayWhenQuadPointsPresent() throws Exception {
        // Setup:
        float[] expectedCoords = {10.0f, 20.0f, 30.0f, 40.0f, 50.0f, 60.0f, 70.0f, 80.0f};
        COSArray quadPointsArray = new COSArray();
        quadPointsArray.setFloatArray(expectedCoords);
        COSDictionary annotDictionary = new COSDictionary();
        annotDictionary.setItem(COSName.QUADPOINTS, quadPointsArray);
        FDFAnnotationTextMarkup instance = new FDFAnnotationHighlight(annotDictionary);

        // Method calls:
        float[] result = instance.getCoords();

        // Assertions:
        assertNotNull(result);
        assertArrayEquals(expectedCoords, result, 0.001f);
    }

    @Test
    void getCoordsReturnsNullWhenQuadPointsNotPresent() throws Exception {
        // Setup:
        COSDictionary annotDictionary = new COSDictionary();
        // COSName.QUADPOINTS is intentionally not added to annotDictionary, so getCOSArray will return null.
        FDFAnnotationTextMarkup instance = new FDFAnnotationHighlight(annotDictionary);

        // Method calls:
        float[] result = instance.getCoords();

        // Assertions:
        assertNull(result);
    }
}