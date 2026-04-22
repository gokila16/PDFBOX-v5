package org.apache.pdfbox.pdmodel;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_saveGraphicsState_Test
{
    @Test
    void saveGraphicsState_inTextModeThrowsIllegalStateException() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        instance.beginText();

        // Method calls:
        // PDAbstractContentStream.saveGraphicsState() is called within assertThrows

        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.saveGraphicsState());
        _doc_instance.close();
    }

    @Test
    void saveGraphicsState_emptyStacksWritesOperator() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream(); // Create an output stream to capture content
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance, outputStream); // Pass the output stream to the constructor

        // Method calls:
        instance.saveGraphicsState();
        // Get contents from the ByteArrayOutputStream directly, as PDPageContentStream does not expose getContents()
        String contents = outputStream.toString(StandardCharsets.US_ASCII.name());

        // Assertions:
        Assertions.assertTrue(contents.contains("q\n"));
        _doc_instance.close();
    }
}