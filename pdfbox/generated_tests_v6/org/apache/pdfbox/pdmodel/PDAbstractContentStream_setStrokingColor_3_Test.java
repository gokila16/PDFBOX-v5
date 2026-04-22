package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_setStrokingColor_3_Test {

    @Test
    public void testSetStrokingColorValidInput() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float g = 0.5f; // valid gray value
        instance.setStrokingColor(g);
    }

    @Test
    public void testSetStrokingColorEdgeCase() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float g = 0.0f; // minimum valid gray value
        instance.setStrokingColor(g);
    }

    @Test
    public void testSetStrokingColorInvalidInput() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float g = -0.1f; // invalid gray value
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(g));
    }
}