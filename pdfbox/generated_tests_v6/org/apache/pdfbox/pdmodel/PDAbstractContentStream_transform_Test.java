package org.apache.pdfbox.pdmodel;

import java.awt.geom.AffineTransform;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_transform_Test {

    @Test
    public void transformHappyPath() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Matrix matrix = new Matrix();
        Assertions.assertDoesNotThrow(() -> instance.transform(matrix));
    }

    @Test
    public void transformInTextMode() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        instance.beginText();
        Matrix matrix = new Matrix();
        Assertions.assertThrows(IllegalStateException.class, () -> instance.transform(matrix));
    }

    @Test
    public void transformWithNullMatrix() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Assertions.assertThrows(NullPointerException.class, () -> instance.transform((Matrix) null));
    }
}