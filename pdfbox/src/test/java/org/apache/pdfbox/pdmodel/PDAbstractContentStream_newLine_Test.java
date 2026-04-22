package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDStream;

public class PDAbstractContentStream_newLine_Test {

    @Test
    public void newLineThrowsIllegalStateExceptionWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls:
        // No beginText() call, so inTextMode remains false
        // instance.newLine() will be called inside assertThrows

        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.newLine());
        _doc_instance.close();
    }

    @Test
    public void newLineWritesNextLineOperatorWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls:
        instance.beginText();
        instance.newLine();
        instance.endText();
        instance.close();
        PDStream pdStream = _page_instance.getContents();
        InputStream is = pdStream.createInputStream();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        is.transferTo(baos);
        String content = baos.toString(StandardCharsets.US_ASCII.name());

        // Assertions:
        Assertions.assertEquals("BT\nT*\nET\n", content);
        _doc_instance.close();
    }
}