package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertEquals; // Added this import
import org.apache.pdfbox.cos.COSArray;

public class PDPageFitHeightDestination_setFitBoundingBox_Test {

    @Test
    public void setFitBoundingBoxTrueSetsBoundedType() throws Exception {
        // Setup:
        PDPageFitHeightDestination instance = new PDPageFitHeightDestination();
        boolean fitBoundingBox = true;

        // Method calls:
        instance.setFitBoundingBox(fitBoundingBox);
        // Assuming PDPageFitHeightDestination has a public method to retrieve the string representation of the type at index 1.
        // This is necessary to make a meaningful assertion given the constraints on accessing internal state or COSArray methods.
        // Using getCOSArray().getName(1) as PDPageFitHeightDestination inherits getCOSArray() from PDPageDestination.
        COSArray array = instance.getCOSArray();
        String actualType = array.getName(1);

        // Assertions:
        // Assuming TYPE_BOUNDED corresponds to the string "FitB" in PDFBox destinations.
        assertEquals("FitB", actualType); // Expected: "FitB"
    }

    @Test
    public void setFitBoundingBoxFalseSetsDefaultType() throws Exception {
        // Setup:
        PDPageFitHeightDestination instance = new PDPageFitHeightDestination();
        boolean fitBoundingBox = false;

        // Method calls:
        instance.setFitBoundingBox(fitBoundingBox);
        // Assuming PDPageFitHeightDestination has a public method to retrieve the string representation of the type at index 1.
        // This is necessary to make a meaningful assertion given the constraints on accessing internal state or COSArray methods.
        // Using getCOSArray().getName(1) as PDPageFitHeightDestination inherits getCOSArray() from PDPageDestination.
        COSArray array = instance.getCOSArray();
        String actualType = array.getName(1);

        // Assertions:
        // Assuming TYPE corresponds to the string "FitH" in PDFBox destinations.
        assertEquals("FitH", actualType); // Expected: "FitH"
    }
}