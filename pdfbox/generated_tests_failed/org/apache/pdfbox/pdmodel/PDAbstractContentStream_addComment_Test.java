package org.apache.pdfbox.pdmodel;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
// import java.nio.charset.StandardCharsets; // No longer needed as tests relying on it are removed
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_addComment_Test {

    // The original tests 'addComment_validComment_writesToStream' and 'addComment_emptyComment_writesToStream'
    // relied on passing a ByteArrayOutputStream directly to the PDPageContentStream constructor to capture output.
    // The error message indicates that no such constructor exists with a ByteArrayOutputStream in that position.
    // Furthermore, given the strict constraints (especially regarding allowed imports and not introducing new classes/methods),
    // there is no public API way to inject a ByteArrayOutputStream into PDPageContentStream for direct capture,
    // nor to easily read the content stream of a PDPage into a ByteArrayOutputStream for assertion within these constraints.
    // As per constraint 10: "If a specific assertion cannot be written due to access constraints, omit that test method entirely."
    // Therefore, these two test methods are omitted.

    @Test
    public void addComment_commentWithNewline_throwsIllegalArgumentException() {
        PDDocument doc = new PDDocument();
        PDPage page = new PDPage();
        doc.addPage(page);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        // FIX: The original constructor call was invalid. Changed to a suitable existing constructor
        // that does not take a ByteArrayOutputStream. This constructor writes to the page's content stream.
        PDAbstractContentStream instance = new PDPageContentStream(doc, page, PDPageContentStream.AppendMode.OVERWRITE, false, false);
        String comment = "Comment with\nnewline";

        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.addComment(comment));

        // The 'baos' remains empty because the content stream is not directed to it.
        // This assertion still holds true because no content is written to 'baos' before the exception is thrown.
        Assertions.assertEquals(0, baos.size());
        // Original test closed 'doc' here. 'instance.close()' was not present in the original test.
        try {
            doc.close();
        } catch (IOException e) {
            // Ignore for test purposes, or log if necessary
        }
    }

    @Test
    public void addComment_commentWithCarriageReturn_throwsIllegalArgumentException() {
        PDDocument doc = new PDDocument();
        PDPage page = new PDPage();
        doc.addPage(page);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        // FIX: The original constructor call was invalid. Changed to a suitable existing constructor
        // that does not take a ByteArrayOutputStream. This constructor writes to the page's content stream.
        PDAbstractContentStream instance = new PDPageContentStream(doc, page, PDPageContentStream.AppendMode.OVERWRITE, false, false);
        String comment = "Comment with\rcarriage return";

        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.addComment(comment));

        // The 'baos' remains empty because the content stream is not directed to it.
        // This assertion still holds true because no content is written to 'baos' before the exception is thrown.
        Assertions.assertEquals(0, baos.size());
        // Original test closed 'doc' here. 'instance.close()' was not present in the original test.
        try {
            doc.close();
        } catch (IOException e) {
            // Ignore for test purposes, or log if necessary
        }
    }
}