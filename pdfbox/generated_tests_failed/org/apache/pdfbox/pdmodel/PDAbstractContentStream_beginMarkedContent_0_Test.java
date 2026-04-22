package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;

public class PDAbstractContentStream_beginMarkedContent_0_Test {

    @Test
    void beginMarkedContent_writesCorrectContent() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance, outputStream);
        // Replaced COSName.getPDFName with COSName constructor as getPDFName is hallucinated.
        COSName tag = new COSName("test");

        // Method calls:
        instance.beginMarkedContent(tag);
        instance.close();
        _doc_instance.close();

        // Assertions:
        String expected = "/test BMC\n";
        String actual = outputStream.toString(StandardCharsets.US_ASCII.name());
        Assertions.assertEquals(expected, actual);
    }

    @Test
    void beginMarkedContent_throwsIOException() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        // Custom OutputStream that throws IOException on its first write operation
        OutputStream failingOutputStream = new OutputStream() {
            private boolean firstWrite = true;
            @Override
            public void write(int b) throws IOException {
                if (firstWrite) {
                    firstWrite = false;
                    throw new IOException("Simulated write error");
                }
                // For subsequent writes, if any, just discard
            }
            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                if (firstWrite) {
                    firstWrite = false;
                    throw new IOException("Simulated write error");
                }
                // For subsequent writes, if any, just discard
            }
        };
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance, failingOutputStream);
        // Replaced COSName.getPDFName with COSName constructor as getPDFName is hallucinated.
        COSName tag = new COSName("test");

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.beginMarkedContent(tag));
        _doc_instance.close();
    }
}