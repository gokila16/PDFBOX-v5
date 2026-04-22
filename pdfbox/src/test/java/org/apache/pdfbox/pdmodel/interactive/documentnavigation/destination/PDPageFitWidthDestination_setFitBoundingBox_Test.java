package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;

class PDPageFitWidthDestination_setFitBoundingBox_Test {

    // Assuming PDPageFitWidthDestination is a production class available on the classpath
    // and has the necessary public methods as per the test plan's assumptions.

    @Test
    void setFitBoundingBoxTrueSetsBoundedType() throws Exception {
        // Setup:
        PDPageFitWidthDestination instance = new PDPageFitWidthDestination();
        boolean fitBoundingBox = true;

        // Method calls:
        instance.setFitBoundingBox(fitBoundingBox);

        // Assertions:
        // Assumption: PDPageFitWidthDestination has a public method `String getNameStringAtIndex(int index)`
        // that returns the string representation of the COSName at the specified index.
        String actualName = instance.getNameStringAtIndex(1);
        Assertions.assertEquals("FitB", actualName);
    }

    @Test
    void setFitBoundingBoxFalseSetsDefaultType() throws Exception {
        // Setup:
        PDPageFitWidthDestination instance = new PDPageFitWidthDestination();
        boolean fitBoundingBox = false;

        // Method calls:
        instance.setFitBoundingBox(fitBoundingBox);

        // Assertions:
        // Assumption: PDPageFitWidthDestination has a public method `String getNameStringAtIndex(int index)`
        // that returns the string representation of the COSName at the specified index.
        String actualName = instance.getNameStringAtIndex(1);
        Assertions.assertEquals("Fit", actualName);
    }
}