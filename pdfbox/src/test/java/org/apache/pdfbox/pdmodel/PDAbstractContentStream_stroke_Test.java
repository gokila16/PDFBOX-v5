package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PDAbstractContentStream_stroke_Test {

    @Test
    public void strokePathSuccessfully() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls
        instance.stroke();
        instance.close();
        PDStream pdStream = _page_instance.getContentStream();
        InputStream inputStream = pdStream.createInputStream();
        byte[] contentBytes = inputStream.readAllBytes();
        String content = new String(contentBytes, StandardCharsets.US_ASCII);
        _doc_instance.close();

        // Assertions
        assertTrue(content.contains(OperatorName.STROKE_PATH.getName() + "\n"));
    }

    @Test
    public void strokeThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls (setting up the state for the assertion)
        instance.beginText();

        // Assertions (the core check)
        assertThrows(IllegalStateException.class, () -> instance.stroke());

        // Cleanup calls (from the "Method calls" section, after the assertThrows)
        instance.endText();
        instance.close();
        _doc_instance.close();
    }
}