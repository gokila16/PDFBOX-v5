package org.apache.pdfbox.pdmodel;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.contentstream.PDAbstractContentStream; // Corrected: Added missing import for PDAbstractContentStream
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_closeAndStroke_Test {

    @Test
    public void closeAndStrokeThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        instance.beginText();
        assertThrows(IllegalStateException.class, () -> instance.closeAndStroke());
        instance.endText(); // Clean up state
        instance.close(); // Close the stream
        _doc_instance.close(); // Close the document
    }

    @Test
    public void closeAndStrokeWritesOperatorWhenNotInTextMode() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        instance.closeAndStroke();
        instance.close();
        PDStream contents = _page_instance.getContents();
        assertNotNull(contents);
        InputStream inputStream = contents.createInputStream();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int length;
        while ((length = inputStream.read(buffer)) != -1) {
            outputStream.write(buffer, 0, length);
        }
        String contentString = outputStream.toString(StandardCharsets.US_ASCII.name());
        inputStream.close();
        outputStream.close();
        _doc_instance.close();

        assertEquals(OperatorName.CLOSE_AND_STROKE.getName() + "\n", contentString);
    }
}