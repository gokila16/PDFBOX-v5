package org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageXYZDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem;

public class PDOutlineItem_setDestination_Test {

    @Test
    public void setDestinationWithNonNullPage() throws Exception {
        // Setup:
        PDOutlineItem outlineItem = new PDOutlineItem();
        PDPage page = new PDPage();

        // Method calls:
        outlineItem.setDestination(page);
        PDDestination actualDestination = outlineItem.getDestination();

        // Assertions:
        Assertions.assertNotNull(actualDestination, "Destination should not be null");
        Assertions.assertTrue(actualDestination instanceof PDPageXYZDestination, "Destination should be an instance of PDPageXYZDestination");
    }

    @Test
    public void setDestinationWithNullPage() throws Exception {
        // Setup:
        PDOutlineItem outlineItem = new PDOutlineItem();
        PDPage page = (PDPage) null;

        // Method calls:
        outlineItem.setDestination(page);
        PDDestination actualDestination = outlineItem.getDestination();

        // Assertions:
        Assertions.assertNull(actualDestination, "Destination should be null");
    }
}