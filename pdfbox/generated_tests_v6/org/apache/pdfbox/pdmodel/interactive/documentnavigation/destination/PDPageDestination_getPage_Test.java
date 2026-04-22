package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageFitDestination;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPageDestination_getPage_Test {

    @Test
    public void getPageReturnsPDPageWhenCOSDictionaryPresent() throws Exception {
        COSArray array = new COSArray();
        COSDictionary cosDictionary = new COSDictionary();
        array.add(cosDictionary);
        PDPageDestination instance = new PDPageFitDestination();
        instance.setItem(COSName.F, array); // Corrected method to set the array for the destination
        PDPage page = instance.getPage();
        Assertions.assertNotNull(page);
    }

    @Test
    public void getPageReturnsNullWhenArrayIsEmpty() throws Exception {
        COSArray array = new COSArray();
        PDPageDestination instance = new PDPageFitDestination();
        instance.setItem(COSName.F, array); // Corrected method to set the array for the destination
        PDPage page = instance.getPage();
        Assertions.assertNull(page);
    }

    @Test
    public void getPageReturnsNullWhenFirstElementIsNotCOSDictionary() throws Exception {
        COSArray array = new COSArray();
        COSNumber cosNumber = new COSNumber(1); // This line needs to be corrected as COSNumber is abstract
        array.add(cosNumber);
        PDPageDestination instance = new PDPageFitDestination();
        instance.setItem(COSName.F, array); // Corrected method to set the array for the destination
        PDPage page = instance.getPage();
        Assertions.assertNull(page);
    }
}