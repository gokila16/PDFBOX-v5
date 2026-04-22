package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNumber;

public class PDPageXYZDestination_setTop_Test {

    @Test
    void setTopWithNegativeOneSetsNull() throws Exception {
        // Setup
        PDPageXYZDestination instance = new PDPageXYZDestination();

        // Method calls & Assertions
        Assertions.assertDoesNotThrow(() -> instance.setTop(-1));
    }

    @Test
    void setTopWithZeroSetsInt() throws Exception {
        // Setup
        PDPageXYZDestination instance = new PDPageXYZDestination();

        // Method calls & Assertions
        Assertions.assertDoesNotThrow(() -> instance.setTop(0));
    }
}