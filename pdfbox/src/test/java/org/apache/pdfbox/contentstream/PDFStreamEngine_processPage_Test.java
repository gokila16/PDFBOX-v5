package org.apache.pdfbox.contentstream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.text.PDFTextStripper;

public class PDFStreamEngine_processPage_Test {

    @Test
    public void processPage_withoutContents_doesNotThrowException() throws Exception {
        // Setup
        PDFStreamEngine instance = new PDFTextStripper();
        // Fix: Initialize the writer for PDFTextStripper to prevent NullPointerException
        Writer writer = new StringWriter();
        ((PDFTextStripper) instance).setWriter(writer);
        PDPage page = new PDPage();
        // A newly constructed PDPage() object by default has no content stream,
        // so page.hasContents() will return false.

        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.processPage(page));
    }
}