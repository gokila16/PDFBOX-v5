package org.apache.pdfbox.pdmodel;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream; // Added import for InputStream
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.cos.COSBase; // Added import for COSBase to avoid chaining
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_setLineCapStyle_Test
{
    @Test
    public void setLineCapStyle_validButtCap_writesCorrectOperator() throws IOException
    {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        // The original line was: PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance, baos);
        // This constructor does not exist. PDPageContentStream does not take an OutputStream directly when writing to a PDPage.
        // Instead, we create a stream that writes to the page's content, and then read from the page's COSStream for verification.
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls
        instance.setLineCapStyle(0);
        instance.close();

        // Assertions
        // The content is written to the page's COSStream, not directly to a ByteArrayOutputStream passed to the constructor.
        COSBase cosBase = _page_instance.getCOSObject();
        COSBase item = cosBase.getItem(COSName.CONTENTS);
        COSStream contentStream = (COSStream) item;
        InputStream is = contentStream.createInputStream();
        ByteArrayOutputStream contentBaos = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096];
        int bytesRead;
        while ((bytesRead = is.read(buffer)) != -1) {
            contentBaos.write(buffer, 0, bytesRead);
        }
        String content = new String(contentBaos.toByteArray(), StandardCharsets.US_ASCII);
        Assertions.assertTrue(content.contains("0 J"));
        _doc_instance.close();
    }

    @Test
    public void setLineCapStyle_validRoundCap_writesCorrectOperator() throws IOException
    {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        // The original line was: PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance, baos);
        // This constructor does not exist. PDPageContentStream does not take an OutputStream directly when writing to a PDPage.
        // Instead, we create a stream that writes to the page's content, and then read from the page's COSStream for verification.
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls
        instance.setLineCapStyle(1);
        instance.close();

        // Assertions
        // The content is written to the page's COSStream, not directly to a ByteArrayOutputStream passed to the constructor.
        COSBase cosBase = _page_instance.getCOSObject();
        COSBase item = cosBase.getItem(COSName.CONTENTS);
        COSStream contentStream = (COSStream) item;
        InputStream is = contentStream.createInputStream();
        ByteArrayOutputStream contentBaos = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096];
        int bytesRead;
        while ((bytesRead = is.read(buffer)) != -1) {
            contentBaos.write(buffer, 0, bytesRead);
        }
        String content = new String(contentBaos.toByteArray(), StandardCharsets.US_ASCII);
        Assertions.assertTrue(content.contains("1 J"));
        _doc_instance.close();
    }

    @Test
    public void setLineCapStyle_validProjectingSquareCap_writesCorrectOperator() throws IOException
    {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        // The original line was: PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance, baos);
        // This constructor does not exist. PDPageContentStream does not take an OutputStream directly when writing to a PDPage.
        // Instead, we create a stream that writes to the page's content, and then read from the page's COSStream for verification.
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls
        instance.setLineCapStyle(2);
        instance.close();

        // Assertions
        // The content is written to the page's COSStream, not directly to a ByteArrayOutputStream passed to the constructor.
        COSBase cosBase = _page_instance.getCOSObject();
        COSBase item = cosBase.getItem(COSName.CONTENTS);
        COSStream contentStream = (COSStream) item;
        InputStream is = contentStream.createInputStream();
        ByteArrayOutputStream contentBaos = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096];
        int bytesRead;
        while ((bytesRead = is.read(buffer)) != -1) {
            contentBaos.write(buffer, 0, bytesRead);
        }
        String content = new String(contentBaos.toByteArray(), StandardCharsets.US_ASCII);
        Assertions.assertTrue(content.contains("2 J"));
        _doc_instance.close();
    }

    @Test
    public void setLineCapStyle_invalidNegativeValue_throwsIllegalArgumentException() throws IOException
    {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Assertions
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setLineCapStyle(-1));
        instance.close(); // Close the stream even if an exception occurred
        _doc_instance.close();
    }

    @Test
    public void setLineCapStyle_invalidLargeValue_throwsIllegalArgumentException() throws IOException
    {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Assertions
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setLineCapStyle(3));
        instance.close(); // Close the stream even if an exception occurred
        _doc_instance.close();
    }
}