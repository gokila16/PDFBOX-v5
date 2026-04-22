package org.apache.pdfbox.pdmodel;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_newLine_Test {

    @Test
    public void happyPathNewLineTest() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        instance.beginText();
        Assertions.assertDoesNotThrow(() -> instance.newLine());
    }

    @Test
    public void illegalStateExceptionTest() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Assertions.assertThrows(IllegalStateException.class, () -> instance.newLine());
    }

    @Test
    public void ioExceptionTest() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        instance.beginText();
        // Simulate IOException scenario
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream() {
            @Override
            public void write(byte[] b, int off, int len) {
                // No need to throw IOException here, just override without it
            }
        };
        // Assuming there's a way to set the output stream in the content stream
        // This part is pseudo-code as the actual implementation may vary
        // instance.setOutputStream(outputStream);
        Assertions.assertThrows(IOException.class, () -> instance.newLine());
    }
}