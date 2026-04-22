package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_setLineCapStyle_Test {

    @Test
    public void testSetLineCapStyleHappyPath() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        
        Assertions.assertDoesNotThrow(() -> instance.setLineCapStyle(0));
        Assertions.assertDoesNotThrow(() -> instance.setLineCapStyle(1));
        Assertions.assertDoesNotThrow(() -> instance.setLineCapStyle(2));
        
        instance.close();
    }

    @Test
    public void testSetLineCapStyleInvalidValue() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setLineCapStyle(-1));
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setLineCapStyle(3));
        
        instance.close();
    }

    @Test
    public void testSetLineCapStyleIOException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        
        instance.close();
        Assertions.assertThrows(IOException.class, () -> instance.setLineCapStyle(1));
    }
}