package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.contentstream.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDAbstractContentStream_setLineCapStyle_Test {

    @Test
    public void setLineCapStyle_validButtCap_writesCorrectly() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        int lineCapStyle = 0;
        instance.setLineCapStyle(lineCapStyle);
        instance.close();
        COSStream contentStream = _page_instance.getContents();
        InputStream inputStream = contentStream.createInputStream();
        byte[] contentBytes = inputStream.readAllBytes();
        String actualContent = new String(contentBytes, StandardCharsets.US_ASCII);
        _doc_instance.close();
        assertEquals("0 J\n", actualContent);
    }

    @Test
    public void setLineCapStyle_validRoundCap_writesCorrectly() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        int lineCapStyle = 1;
        instance.setLineCapStyle(lineCapStyle);
        instance.close();
        COSStream contentStream = _page_instance.getContents();
        InputStream inputStream = contentStream.createInputStream();
        byte[] contentBytes = inputStream.readAllBytes();
        String actualContent = new String(contentBytes, StandardCharsets.US_ASCII);
        _doc_instance.close();
        assertEquals("1 J\n", actualContent);
    }

    @Test
    public void setLineCapStyle_validProjectingSquareCap_writesCorrectly() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        int lineCapStyle = 2;
        instance.setLineCapStyle(lineCapStyle);
        instance.close();
        COSStream contentStream = _page_instance.getContents();
        InputStream inputStream = contentStream.createInputStream();
        byte[] contentBytes = inputStream.readAllBytes();
        String actualContent = new String(contentBytes, StandardCharsets.US_ASCII);
        _doc_instance.close();
        assertEquals("2 J\n", actualContent);
    }

    @Test
    public void setLineCapStyle_invalidNegativeValue_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        int lineCapStyle = -1;
        assertThrows(IllegalArgumentException.class, () -> instance.setLineCapStyle(lineCapStyle));
        instance.close();
        _doc_instance.close();
    }

    @Test
    public void setLineCapStyle_invalidPositiveValue_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        int lineCapStyle = 3;
        assertThrows(IllegalArgumentException.class, () -> instance.setLineCapStyle(lineCapStyle));
        instance.close();
        _doc_instance.close();
    }
}