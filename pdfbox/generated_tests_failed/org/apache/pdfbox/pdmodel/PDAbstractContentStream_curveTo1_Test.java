package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream; // Added for stream handling
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDStream;

public class PDAbstractContentStream_curveTo1_Test {

    @Test
    void curveTo1_appendsOperatorWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x1 = 10.0f;
        float y1 = 20.0f;
        float x3 = 30.0f;
        float y3 = 40.0f;

        // Method calls:
        instance.curveTo1(x1, y1, x3, y3);
        instance.close();
        PDStream contents = _page_instance.getContents();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        // Fix for "cannot find symbol: method transferTo(java.io.ByteArrayOutputStream)"
        // and "incompatible types" error, likely due to Java version < 9
        try (InputStream is = contents.createInputStream()) {
            byte[] buffer = new byte[4096];
            int length;
            while ((length = is.read(buffer)) != -1) {
                baos.write(buffer, 0, length);
            }
        }
        // Fix for "no suitable method found for toString(java.nio.charset.Charset)"
        // likely due to Java version < 10
        String actualContent = baos.toString(StandardCharsets.US_ASCII.name());
        _doc_instance.close();

        // Assertions:
        Assertions.assertEquals("10 20 30 40 v\n", actualContent);
    }

    @Test
    void curveTo1_throwsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x1 = 10.0f;
        float y1 = 20.0f;
        float x3 = 30.0f;
        float y3 = 40.0f;

        // Method calls:
        instance.beginText();
        Assertions.assertThrows(IllegalStateException.class, () -> instance.curveTo1(x1, y1, x3, y3));
        instance.endText();
        instance.close();
        _doc_instance.close();
    }
}