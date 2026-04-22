package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.cos.COSStream;

public class PDAbstractContentStream_clip_Test {

    @Test
    void clipThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        instance.beginText();

        Assertions.assertThrows(IllegalStateException.class, () -> instance.clip());
        instance.close();
        _doc_instance.close();
    }

    @Test
    void clipWritesCorrectOperatorsWhenNotInTextMode() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        instance.clip();
        instance.close();
        COSStream contentStream = _page_instance.getContentStream();
        InputStream is = contentStream.createInputStream();
        byte[] contentBytes = is.readAllBytes();
        String content = new String(contentBytes, StandardCharsets.US_ASCII);

        Assertions.assertTrue(content.contains("W n\n"));
        Assertions.assertTrue(content.contains("n\n"));
        _doc_instance.close();
    }
}