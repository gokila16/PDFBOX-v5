package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName; // Added for the fix
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDPageDestination_getPage_Test {

    @Test
    public void getPageReturnsNullWhenArrayIsEmpty() throws Exception {
        // Scenario: The internal COSArray is empty, leading to the method returning null.
        // Covers branches: Branch 1 (false)
        // Setup:
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        // Fix: Corrected package for PDPageDestination and PDPageFitDestination
        org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination instance = new org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageFitDestination(cosArray);
        // Method calls:
        org.apache.pdfbox.pdmodel.PDPage result = instance.getPage();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getPageReturnsNullWhenFirstElementIsNotCOSDictionary() throws Exception {
        // Scenario: The internal COSArray contains elements, but the first element is not a COSDictionary, leading to the method returning null.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup:
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        // Fix: COSNumber is abstract and cannot be instantiated. Replaced with COSName, which is concrete and allowed.
        // The variable name is also changed from cosNumber to cosName to reflect the type change.
        org.apache.pdfbox.cos.COSName cosName = new org.apache.pdfbox.cos.COSName("SomeName");
        // Fix: Changed to add cosName instead of cosNumber
        cosArray.add(cosName);
        // Fix: Corrected package for PDPageDestination and PDPageFitDestination
        org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination instance = new org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageFitDestination(cosArray);
        // Method calls:
        org.apache.pdfbox.pdmodel.PDPage result = instance.getPage();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getPageReturnsPDPageWhenFirstElementIsCOSDictionary() throws Exception {
        // Scenario: The internal COSArray contains a COSDictionary as its first element, leading to a PDPage object being returned.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.cos.COSDictionary cosDictionary = new org.apache.pdfbox.cos.COSDictionary();
        cosArray.add(cosDictionary);
        // Fix: Corrected package for PDPageDestination and PDPageFitDestination
        org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination instance = new org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageFitDestination(cosArray);
        // Method calls:
        org.apache.pdfbox.pdmodel.PDPage result = instance.getPage();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(org.apache.pdfbox.pdmodel.PDPage.class, result);
    }
}