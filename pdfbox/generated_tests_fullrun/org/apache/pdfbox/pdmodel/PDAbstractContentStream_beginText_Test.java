package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_beginText_Test
{
    @Test
    void beginTextSuccessfully() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls & Assertions:
        Assertions.assertDoesNotThrow(() -> instance.beginText());
        
        // Cleanup (not explicitly in plan, but good practice for resources)
        instance.close();
        _doc_instance.close();
    }

    @Test
    void beginTextThrowsIllegalStateExceptionOnNestedCall() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        instance.beginText(); // First call to enter text mode

        // Method calls & Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.beginText());

        // Cleanup (not explicitly in plan, but good practice for resources)
        instance.close();
        _doc_instance.close();
    }
}