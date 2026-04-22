package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;

public class PDPageDestination_getPageNumber_Test {

    @Test
    public void happyPathTest() throws IOException, URISyntaxException {
        PDPageFitDestination instance = new PDPageFitDestination();
        COSArray array = new COSArray();
        COSNumber cosNumber = COSNumber.get("5");
        array.add(cosNumber);
        instance.setCOSArray(array); // Corrected method name
        Assertions.assertEquals(5, instance.getPageNumber());
    }

    @Test
    public void emptyArrayTest() throws IOException, URISyntaxException {
        PDPageFitDestination instance = new PDPageFitDestination();
        COSArray array = new COSArray();
        instance.setCOSArray(array); // Corrected method name
        Assertions.assertEquals(-1, instance.getPageNumber());
    }

    @Test
    public void nonCOSNumberTest() throws IOException, URISyntaxException {
        PDPageFitDestination instance = new PDPageFitDestination();
        COSArray array = new COSArray();
        COSBase cosBase = new COSDictionary(); // Non-COSNumber object
        array.add(cosBase);
        instance.setCOSArray(array); // Corrected method name
        Assertions.assertEquals(-1, instance.getPageNumber());
    }
}