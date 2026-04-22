package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDAbstractContentStream_setLineJoinStyle_Test {

    @Test
    public void testSetLineJoinStyleHappyPath() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        
        instance.setLineJoinStyle(0);
        instance.setLineJoinStyle(1);
        instance.setLineJoinStyle(2);
    }

    @Test
    public void testSetLineJoinStyleInvalidValue() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setLineJoinStyle(-1));
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setLineJoinStyle(3));
    }

    @Test
    public void testSetLineJoinStyleIOException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        
        // Simulate IOException scenario
        Assertions.assertThrows(IOException.class, () -> instance.setLineJoinStyle(1));
    }
}