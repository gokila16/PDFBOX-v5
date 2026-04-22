package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageFitDestination; // Added missing import for the class under test

public class PDPageFitDestination_setFitBoundingBox_Test {

    @Test
    public void setFitBoundingBox_true() throws Exception {
        // Scenario: Verify that when fitBoundingBox is true, the COSArray at index 1 is set to COSName.BOUNDED.
        // Covers branches: Branch 1 (true path)
        // Setup:
        PDPageFitDestination instance = new PDPageFitDestination();
        boolean fitBoundingBox = true;

        // Method calls:
        instance.setFitBoundingBox(fitBoundingBox);

        // Assertions:
        COSArray cosArray = instance.getCOSArray();
        Object cosObject = cosArray.get(1);
        Assertions.assertNotNull(cosObject);
        String name = cosObject.toString();
        Assertions.assertEquals("/Bounded", name);
    }

    @Test
    public void setFitBoundingBox_false() throws Exception {
        // Scenario: Verify that when fitBoundingBox is false, the COSArray at index 1 is set to COSName.FIT.
        // Covers branches: Branch 1 (false path)
        // Setup:
        PDPageFitDestination instance = new PDPageFitDestination();
        boolean fitBoundingBox = false;

        // Method calls:
        instance.setFitBoundingBox(fitBoundingBox);

        // Assertions:
        COSArray cosArray = instance.getCOSArray();
        Object cosObject = cosArray.get(1);
        Assertions.assertNotNull(cosObject);
        String name = cosObject.toString();
        Assertions.assertEquals("/Fit", name);
    }
}