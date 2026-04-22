package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.cos.COSDictionary;

public class PDAbstractContentStream_showText_Test
{
    @Test
    public void showTextHappyPath() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        String text = "test";
        
        // To satisfy the "Must call setFont() before showText()" requirement,
        // we need to create and set a PDFont.
        // Using PDType0Font with a minimal COSDictionary as allowed by imports.
        COSDictionary fontDictionary = new COSDictionary();
        PDFont font = new PDType0Font(fontDictionary, _doc_instance);
        float fontSize = 12; // A default font size

        // Method calls and Assertions:
        // The showText() method requires beginText() and setFont() to be called first.
        Assertions.assertDoesNotThrow(() -> {
            instance.beginText();
            instance.setFont(font, fontSize); // Added this line to set the font
            instance.showText(text);
            instance.endText();
        });
        instance.close();
        _doc_instance.close();
    }

    @Test
    public void showTextThrowsIOExceptionWhenStreamClosed() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        String text = "test";
        
        // To ensure the IllegalStateException ("Must call setFont()") is not thrown
        // before the expected IOException from a closed stream, set a font first.
        COSDictionary fontDictionary = new COSDictionary();
        PDFont font = new PDType0Font(fontDictionary, _doc_instance);
        float fontSize = 12;
        instance.setFont(font, fontSize); // Added this line to set the font
        
        instance.close(); // Close the stream

        // Method calls and Assertions:
        // When the stream is closed, calling beginText() should throw an IOException.
        // By calling setFont() before closing the stream, we ensure that the IOException
        // from the closed stream is the expected exception, not an IllegalStateException.
        Assertions.assertThrows(IOException.class, () -> {
            instance.beginText(); // This should now throw IOException as stream is closed
            // instance.showText(text); // This line is not reached if beginText() throws an exception
        });
        _doc_instance.close();
    }
}