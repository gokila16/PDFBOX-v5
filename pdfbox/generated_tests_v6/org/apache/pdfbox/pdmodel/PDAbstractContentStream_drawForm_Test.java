package org.apache.pdfbox.pdmodel;

import java.awt.geom.AffineTransform;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.graphics.PDStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDAbstractContentStream_drawForm_Test {

    @Test
    void drawFormHappyPath() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDFormXObject form = new PDFormXObject((PDStream) null);
        Assertions.assertDoesNotThrow(() -> instance.drawForm(form));
    }

    @Test
    void drawFormThrowsIllegalStateException() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDFormXObject form = new PDFormXObject((PDStream) null);
        Assertions.assertThrows(IllegalStateException.class, () -> instance.drawForm(form));
    }

    @Test
    void drawFormThrowsIOException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDFormXObject form = new PDFormXObject((PDStream) null);
        instance.close(); // Close the stream to simulate failure
        Assertions.assertThrows(IOException.class, () -> instance.drawForm(form));
    }
}