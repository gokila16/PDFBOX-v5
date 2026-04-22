package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.util.Locale;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_addRect_Test {

    @Test
    public void addRect_happyPath_writesCorrectContent() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x = 10.5f;
        float y = 20.0f;
        float width = 100.25f;
        float height = 50.0f;
        NumberFormat format = NumberFormat.getInstance(Locale.US);
        format.setGroupingUsed(false);
        format.setMaximumFractionDigits(10);
        format.setMinimumFractionDigits(0);
        format.setMinimumIntegerDigits(1);
        String expectedX = format.format(x);
        String expectedY = format.format(y);
        String expectedWidth = format.format(width);
        String expectedHeight = format.format(height);
        String expectedContent = expectedX + " " + expectedY + " " + expectedWidth + " " + expectedHeight + " re\n";

        instance.addRect(x, y, width, height);
        instance.close();
        // The error indicates that _page_instance.getContents() returns an InputStream,
        // not a PDStream. Therefore, the variable 'contents' must be of type InputStream.
        // Consequently, 'createInputStream()' is not needed as 'contents' is already the InputStream.
        InputStream contents = _page_instance.getContents();
        InputStream is = contents;
        byte[] buffer = new byte[is.available()];
        is.read(buffer);
        String actualContent = new String(buffer, StandardCharsets.US_ASCII);
        is.close();
        _doc_instance.close();

        Assertions.assertEquals(expectedContent, actualContent);
    }

    @Test
    public void addRect_inTextMode_throwsIllegalStateException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x = 0.0f;
        float y = 0.0f;
        float width = 0.0f;
        float height = 0.0f;

        instance.beginText();
        Assertions.assertThrows(IllegalStateException.class, () -> instance.addRect(x, y, width, height));
        instance.close();
        _doc_instance.close();
    }

    @Test
    public void addRect_withZeroAndNegativeValues_writesCorrectContent() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x = -5.0f;
        float y = 0.0f;
        float width = 10.0f;
        float height = -20.0f;
        NumberFormat format = NumberFormat.getInstance(Locale.US);
        format.setGroupingUsed(false);
        format.setMaximumFractionDigits(10);
        format.setMinimumFractionDigits(0);
        format.setMinimumIntegerDigits(1);
        String expectedX = format.format(x);
        String expectedY = format.format(y);
        String expectedWidth = format.format(width);
        String expectedHeight = format.format(height);
        String expectedContent = expectedX + " " + expectedY + " " + expectedWidth + " " + expectedHeight + " re\n";

        instance.addRect(x, y, width, height);
        instance.close();
        // The error indicates that _page_instance.getContents() returns an InputStream,
        // not a PDStream. Therefore, the variable 'contents' must be of type InputStream.
        // Consequently, 'createInputStream()' is not needed as 'contents' is already the InputStream.
        InputStream contents = _page_instance.getContents();
        InputStream is = contents;
        byte[] buffer = new byte[is.available()];
        is.read(buffer);
        String actualContent = new String(buffer, StandardCharsets.US_ASCII);
        is.close();
        _doc_instance.close();

        Assertions.assertEquals(expectedContent, actualContent);
    }
}