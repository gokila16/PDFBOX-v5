package org.apache.pdfbox.pdmodel;

import java.awt.geom.AffineTransform;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_drawImage_1_Test {

    @Test
    public void drawImageHappyPath() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDImageXObject image = new PDImageXObject((PDDocument) null);
        Matrix matrix = new Matrix();
        Assertions.assertDoesNotThrow(() -> instance.drawImage(image, matrix));
    }

    @Test
    public void drawImageThrowsIllegalStateException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDImageXObject image = new PDImageXObject((PDDocument) null);
        Matrix matrix = new Matrix();
        instance.beginText();
        Assertions.assertThrows(IllegalStateException.class, () -> instance.drawImage(image, matrix));
    }

    @Test
    public void drawImageThrowsIOException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDImageXObject image = new PDImageXObject((PDDocument) null);
        Matrix matrix = new Matrix();
        instance.close();
        Assertions.assertThrows(IOException.class, () -> instance.drawImage(image, matrix));
    }
}