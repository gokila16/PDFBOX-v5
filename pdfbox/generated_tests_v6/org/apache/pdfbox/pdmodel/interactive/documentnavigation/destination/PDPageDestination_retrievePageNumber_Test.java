package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPageDestination_retrievePageNumber_Test {

    @Test
    public void retrievePageNumberReturnsCorrectValueForCOSNumber() throws Exception {
        PDPageDestination instance = new PDPageFitDestination();
        COSArray array = new COSArray();
        COSNumber cosNumber = COSNumber.get("5");
        array.add(cosNumber);
        instance.setItem(COSName.D, (COSBase) array);
        int result = instance.retrievePageNumber();
        Assertions.assertEquals(5, result);
    }

    @Test
    public void retrievePageNumberReturnsCorrectValueForCOSDictionary() throws Exception {
        PDPageDestination instance = new PDPageFitDestination();
        COSArray array = new COSArray();
        COSDictionary cosDictionary = new COSDictionary();
        // TODO: Set up the COSDictionary to point to a valid page in the page tree
        array.add(cosDictionary);
        instance.setItem(COSName.D, (COSBase) array);
        int expectedPageNumber = 0; // Set this to the expected page number based on your setup
        int result = instance.retrievePageNumber();
        Assertions.assertEquals(expectedPageNumber, result);
    }

    @Test
    public void retrievePageNumberReturnsMinusOneForEmptyArray() throws Exception {
        PDPageDestination instance = new PDPageFitDestination();
        COSArray array = new COSArray();
        instance.setItem(COSName.D, (COSBase) array);
        int result = instance.retrievePageNumber();
        Assertions.assertEquals(-1, result);
    }
}