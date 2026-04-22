package org.apache.pdfbox.contentstream;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFStreamEngine_processPage_Test {

    @Test
    public void processPage_happyPath() throws IOException {
        org.apache.pdfbox.text.PDFTextStripper instance = new org.apache.pdfbox.text.PDFTextStripper();
        PDPage page = new PDPage();
        page.setResources(new org.apache.pdfbox.pdmodel.PDResources()); // Ensure resources are set
        boolean isProcessingPage = page.hasContents();
        instance.processPage(page);
        Assertions.assertTrue(isProcessingPage, "The page should be processed.");
    }

    @Test
    public void processPage_noContents() throws IOException {
        org.apache.pdfbox.text.PDFTextStripper instance = new org.apache.pdfbox.text.PDFTextStripper();
        PDPage page = new PDPage();
        page.setResources(new org.apache.pdfbox.pdmodel.PDResources()); // Ensure resources are set
        boolean isProcessingPage = page.hasContents();
        instance.processPage(page);
        Assertions.assertFalse(isProcessingPage, "The page should not be processed.");
    }

    @Test
    public void processPage_ioException() throws IOException {
        org.apache.pdfbox.text.PDFTextStripper instance = new org.apache.pdfbox.text.PDFTextStripper();
        PDPage page = new PDPage();
        page.setResources(new org.apache.pdfbox.pdmodel.PDResources()); // Ensure resources are set
        Assertions.assertThrows(IOException.class, () -> instance.processPage(page), "IOException should be thrown when accessing the stream.");
    }
}