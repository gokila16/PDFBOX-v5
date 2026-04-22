package org.apache.pdfbox.pdmodel;

import java.awt.geom.AffineTransform;
import java.io.File;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDAbstractContentStream_drawImage_0_Test {

    @Test
    void drawImageHappyPath() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDImageXObject image = PDImageXObject.createFromFileByContent((File) null, _doc_instance);
        float x = 100.0f;
        float y = 150.0f;
        float width = 200.0f;
        float height = 100.0f;
        Assertions.assertDoesNotThrow(() -> instance.drawImage(image, x, y, width, height));
    }

    @Test
    void drawImageInTextMode() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDImageXObject image = PDImageXObject.createFromFileByContent((File) null, _doc_instance);
        instance.beginText();
        Assertions.assertThrows(IllegalStateException.class, () -> instance.drawImage(image, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    @Test
    void drawImageWithZeroSize() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDImageXObject image = PDImageXObject.createFromFileByContent((File) null, _doc_instance);
        float x = 0.0f;
        float y = 0.0f;
        float width = 0.0f;
        float height = 0.0f;
        Assertions.assertDoesNotThrow(() -> instance.drawImage(image, x, y, width, height));
    }
}