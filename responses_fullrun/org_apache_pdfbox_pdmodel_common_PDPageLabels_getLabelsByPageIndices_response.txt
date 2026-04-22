package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;

public class PDPageLabels_getLabelsByPageIndices_Test {

    // Assuming PDPageLabels is a class that exists in the org.apache.pdfbox.pdmodel.common package
    // and has a constructor PDPageLabels(PDDocument document)
    // and a method public String[] getLabelsByPageIndices()

    @Test
    void getLabelsByPageIndices_nullDocument_throwsNullPointerException() {
        // Setup:
        PDPageLabels instance = new PDPageLabels(/* PDDocument */null);
        // Method calls:
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.getLabelsByPageIndices());
    }

    @Test
    void getLabelsByPageIndices_emptyDocument_returnsEmptyArray() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        PDPageLabels instance = new PDPageLabels(document);
        // Method calls:
        String[] labels = instance.getLabelsByPageIndices();
        document.close();
        // Assertions:
        Assertions.assertNotNull(labels);
        Assertions.assertEquals(0, labels.length);
    }

    @Test
    void getLabelsByPageIndices_documentWithMultiplePages_returnsDefaultLabels() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        document.addPage(new org.apache.pdfbox.pdmodel.PDPage());
        document.addPage(new org.apache.pdfbox.pdmodel.PDPage());
        document.addPage(new org.apache.pdfbox.pdmodel.PDPage());
        PDPageLabels instance = new PDPageLabels(document);
        // Method calls:
        String[] labels = instance.getLabelsByPageIndices();
        document.close();
        // Assertions:
        Assertions.assertNotNull(labels);
        Assertions.assertEquals(3, labels.length);
        Assertions.assertEquals("1", labels[0]);
        Assertions.assertEquals("2", labels[1]);
        Assertions.assertEquals("3", labels[2]);
    }
}