package org.apache.pdfbox.pdmodel;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_moveTo_Test {

    @Test
    public void testMoveTo_inTextMode_throwsIllegalStateException() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x = 10.0f;
        float y = 20.0f;

        // Method calls:
        instance.beginText();
        
        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.moveTo(x, y));
        
        // Cleanup
        instance.close();
        _doc_instance.close();
    }

    @Test
    public void testMoveTo_notInTextMode_writesCorrectContent() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float x = 10.5f;
        float y = 20.75f;

        // Method calls:
        instance.moveTo(x, y);
        instance.close();
        PDStream contents = _page_instance.getContents();
        // The error message "incompatible types: java.io.InputStream cannot be converted to org.apache.pdfbox.pdmodel.common.PDStream"
        // on line 51, column 55 implies that the compiler found a `java.io.InputStream` (from `contents.createInputStream()`)
        // but expected an `org.apache.pdfbox.pdmodel.common.PDStream` for the variable `inputStream`.
        // This indicates that the variable `inputStream` was previously declared as `PDStream`.
        // The correct type for the variable receiving the return value of `contents.createInputStream()` is `java.io.InputStream`.
        // The provided code already declares `inputStream` as `java.io.InputStream`, which is the correct fix.
        // Therefore, no change is needed to this line as it is already correct.
        InputStream inputStream = contents.createInputStream();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int len;
        while ((len = inputStream.read(buffer)) != -1) {
            baos.write(buffer, 0, len);
        }
        String content = baos.toString(StandardCharsets.US_ASCII.name());
        inputStream.close();
        _doc_instance.close();

        // Assertions:
        Assertions.assertEquals("10.5 20.75 m\n", content);
    }
}