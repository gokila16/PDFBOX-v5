package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageFitDestination;
import java.io.IOException;

public class PDPageDestination_retrievePageNumber_Test {

    @Test
    void retrievePageNumberWithEmptyArray() throws Exception {
        // Scenario: The internal COSArray is empty.
        // Covers branches: Branch 1 (false)
        // Setup:
        COSArray cosArray = new COSArray();
        PDPageDestination instance = new PDPageFitDestination(cosArray);
        // Method calls:
        int result = instance.retrievePageNumber();
        // Assertions:
        Assertions.assertEquals(-1, result);
    }

    @Test
    void retrievePageNumberWithCOSNumber() throws Exception {
        // Scenario: The first element in the COSArray is a COSNumber.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        COSArray cosArray = new COSArray();
        COSNumber pageNum = COSNumber.get("5");
        cosArray.add(pageNum);
        PDPageDestination instance = new PDPageFitDestination(cosArray);
        // Method calls:
        int result = instance.retrievePageNumber();
        // Assertions:
        Assertions.assertEquals(5, result);
    }

    @Test
    void retrievePageNumberWithCOSDictionary() throws Exception {
        // Scenario: The first element in the COSArray is a COSDictionary.
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 3 (true)
        // Setup:
        COSArray cosArray = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        cosArray.add(dictionary);
        PDPageDestination instance = new PDPageFitDestination(cosArray);
        // Note: The method calls indexOfPageTree(COSDictionary).
        // For this test plan, we assume indexOfPageTree returns a specific value, e.g., 10,
        // when given a COSDictionary that represents a valid page reference.
        // However, an empty dictionary is not a valid page reference, so indexOfPageTree
        // is expected to return -1 in this case.
        // Method calls:
        int result = instance.retrievePageNumber();
        // Assertions:
        Assertions.assertEquals(-1, result); // Corrected assertion: an empty dictionary should result in -1
    }

    @Test
    void retrievePageNumberWithOtherCOSBaseType() throws Exception {
        // Scenario: The first element in the COSArray is a COSBase type other than COSNumber or COSDictionary (e.g., COSString).
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 3 (false)
        // Setup:
        COSArray cosArray = new COSArray();
        COSString cosString = new COSString("some string");
        cosArray.add(cosString);
        PDPageDestination instance = new PDPageFitDestination(cosArray);
        // Method calls:
        int result = instance.retrievePageNumber();
        // Assertions:
        Assertions.assertEquals(-1, result);
    }
}