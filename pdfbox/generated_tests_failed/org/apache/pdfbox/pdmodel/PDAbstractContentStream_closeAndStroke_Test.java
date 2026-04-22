package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream; // Added for InputStream type
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDStream;

public class PDAbstractContentStream_closeAndStroke_Test {

    @Test
    void closeAndStroke_NotInTextMode_WritesOperator() throws IOException {
        PDDocument _doc_instance = null;
        PDAbstractContentStream instance = null;
        try {
            _doc_instance = new PDDocument();
            PDPage _page_instance = new PDPage();
            _doc_instance.addPage(_page_instance);
            instance = new PDPageContentStream(_doc_instance, _page_instance);

            instance.closeAndStroke();

            PDStream contentStream = _page_instance.getContents(); // Fix 1: Changed getContentStream() to getContents()
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            InputStream inputStream = contentStream.createInputStream(); // Fix 2a: Assign to InputStream to avoid chaining and unimportable type
            long bytesCopied = inputStream.transferTo(baos); // Fix 2b: Replaced ByteArrayOutputStream.write(InputStream) with InputStream.transferTo(OutputStream) and assigned return value
            byte[] contentBytes = baos.toByteArray(); // Fix 3a: Get byte array to avoid chaining
            String content = new String(contentBytes, StandardCharsets.ISO_8859_1); // Fix 3b: Use new String(byte[], Charset)
            Assertions.assertTrue(content.contains("s"));
        } finally {
            if (instance != null) {
                instance.close();
            }
            if (_doc_instance != null) {
                _doc_instance.close();
            }
        }
    }

    @Test
    void closeAndStroke_InTextMode_ThrowsIllegalStateException() throws IOException {
        PDDocument _doc_instance = null;
        PDAbstractContentStream instance = null;
        try {
            _doc_instance = new PDDocument();
            PDPage _page_instance = new PDPage();
            _doc_instance.addPage(_page_instance);
            instance = new PDPageContentStream(_doc_instance, _page_instance);

            instance.beginText();
            Assertions.assertThrows(IllegalStateException.class, () -> instance.closeAndStroke());
        } finally {
            if (instance != null) {
                instance.close();
            }
            if (_doc_instance != null) {
                _doc_instance.close();
            }
        }
    }
}