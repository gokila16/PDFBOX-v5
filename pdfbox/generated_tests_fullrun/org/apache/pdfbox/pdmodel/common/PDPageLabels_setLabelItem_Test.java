package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;

public class PDPageLabels_setLabelItem_Test {

    @Test
    public void setLabelItemThrowsExceptionForNegativeStartPage() throws Exception {
        // Setup:
        PDPageLabels instance = new PDPageLabels(/* PDDocument */null);
        int startPage = -1;
        PDPageLabelRange item = new PDPageLabelRange();

        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setLabelItem(startPage, item));
    }

    @Test
    public void setLabelItemSuccessfullyAddsLabelRange() throws Exception {
        // Setup:
        PDPageLabels instance = new PDPageLabels(/* PDDocument */null);
        int startPage = 5;
        PDPageLabelRange item = new PDPageLabelRange();
        item.setPrefix("Page");
        item.setStart(1);
        item.setStyle("Decimal");

        // Method calls:
        instance.setLabelItem(startPage, item);
        PDPageLabelRange retrievedItem = instance.getPageLabelRange(startPage); // Assuming getPageLabelRange is a public method of PDPageLabels

        // Assertions:
        Assertions.assertNotNull(retrievedItem);
        Assertions.assertSame(item, retrievedItem);
    }
}