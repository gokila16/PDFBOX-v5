package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationFreeText;
import org.apache.pdfbox.cos.COSDictionary;

public class PDAnnotationFreeText_setRectDifferences_Test {

    @Test
    void setRectDifferences_validInputs_noExceptionThrown() throws Exception {
        // Setup
        PDAnnotationFreeText instance = new PDAnnotationFreeText();
        float differenceLeft = 0.0f;
        float differenceTop = 0.0f;
        float differenceRight = 0.0f;
        float differenceBottom = 0.0f;

        // Method calls
        instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom);

        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom));
    }
}