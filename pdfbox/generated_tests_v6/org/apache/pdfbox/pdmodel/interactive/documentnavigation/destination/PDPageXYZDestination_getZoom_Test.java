package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNumber;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.net.URISyntaxException;

public class PDPageXYZDestination_getZoom_Test {

    @Test
    public void testGetZoomWithValidCOSNumber() throws IOException, URISyntaxException {
        COSArray array = new COSArray();
        COSNumber cosNumber = COSNumber.get("1.5");
        array.add(cosNumber);
        PDPageXYZDestination instance = new PDPageXYZDestination(array); // Assuming constructor takes COSArray
        Assertions.assertEquals(1.5f, instance.getZoom());
    }

    @Test
    public void testGetZoomWithNoCOSNumber() throws IOException, URISyntaxException {
        COSArray array = new COSArray();
        PDPageXYZDestination instance = new PDPageXYZDestination(array); // Assuming constructor takes COSArray
        Assertions.assertEquals(-1, instance.getZoom());
    }

    @Test
    public void testGetZoomWithInvalidObject() throws IOException, URISyntaxException {
        COSArray array = new COSArray();
        COSBase invalidObject = new COSFloat(2.0f);
        array.add(invalidObject);
        PDPageXYZDestination instance = new PDPageXYZDestination(array); // Assuming constructor takes COSArray
        Assertions.assertEquals(-1, instance.getZoom());
    }
}