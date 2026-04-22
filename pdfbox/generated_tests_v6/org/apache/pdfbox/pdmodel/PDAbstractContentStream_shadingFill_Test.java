package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDAbstractContentStream_shadingFill_Test {

    @Test
    void happyPathShadingFill() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDShading shading = PDShading.create(new COSDictionary()); // Use a valid shading dictionary
        Assertions.assertDoesNotThrow(() -> instance.shadingFill(shading));
    }

    @Test
    void shadingFillThrowsIllegalStateExceptionInTextBlock() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDShading shading = PDShading.create(new COSDictionary()); // Use a valid shading dictionary
        instance.beginText();
        Assertions.assertThrows(IllegalStateException.class, () -> instance.shadingFill(shading));
    }

    @Test
    void shadingFillThrowsIOExceptionOnInvalidShading() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDShading shading = PDShading.create(new COSDictionary()); // Use a valid shading dictionary
        Assertions.assertThrows(IOException.class, () -> instance.shadingFill(shading));
    }
}