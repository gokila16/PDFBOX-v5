package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.image.PDInlineImage;
import org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_drawImage_2_Test
{
    @Test
    void drawImageThrowsIllegalStateExceptionWhenInTextMode() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDInlineImage inlineImage = new PDInlineImage(/* COSDictionary */null, /* byte[] */null, /* PDResources */null);
        float x = 0.0f;
        float y = 0.0f;
        float width = 100.0f;
        float height = 100.0f;
        instance.beginText();

        // Assertions:
        assertThrows(IllegalStateException.class, () -> instance.drawImage(inlineImage, x, y, width, height));
        
        // Clean up (not strictly required by plan, but good practice for resources)
        instance.close();
        _doc_instance.close();
    }

    @Test
    void drawImageThrowsNullPointerExceptionWhenInlineImageDictionaryIsNull() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDInlineImage inlineImage = new PDInlineImage(/* COSDictionary */null, /* byte[] */null, /* PDResources */null);
        float x = 0.0f;
        float y = 0.0f;
        float width = 100.0f;
        float height = 100.0f;
        // inTextMode is false by default for PDPageContentStream

        // Assertions:
        assertThrows(NullPointerException.class, () -> instance.drawImage(inlineImage, x, y, width, height));

        // Clean up (not strictly required by plan, but good practice for resources)
        instance.close();
        _doc_instance.close();
    }
}