package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import java.lang.IllegalStateException;

public class PDAbstractContentStream_fillEvenOdd_Test {

    @Test
    void fillEvenOddThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance, PDPageContentStream.AppendMode.OVERWRITE, false, false, outputStream);
        instance.beginText();
        Assertions.assertThrows(IllegalStateException.class, () -> instance.fillEvenOdd());
        instance.endText(); // Clean up text mode
        instance.close();
        _doc_instance.close();
    }

    @Test
    void fillEvenOddWritesOperatorWhenNotInTextMode() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance, PDPageContentStream.AppendMode.OVERWRITE, false, false, outputStream);
        instance.fillEvenOdd();
        instance.close();
        _doc_instance.close();
        String output = outputStream.toString(StandardCharsets.US_ASCII.name());
        Assertions.assertTrue(output.contains("f*\n"));
    }

    @Test
    void fillEvenOddThrowsIOExceptionWhenOutputStreamFails() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        OutputStream failingOutputStream = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                throw new IOException("Simulated write error");
            }
        };
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance, PDPageContentStream.AppendMode.OVERWRITE, false, false, failingOutputStream);
        Assertions.assertThrows(IOException.class, () -> instance.fillEvenOdd());
        instance.close();
        _doc_instance.close();
    }
}