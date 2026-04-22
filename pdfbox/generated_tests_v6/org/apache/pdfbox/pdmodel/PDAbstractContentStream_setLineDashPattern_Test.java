package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDAbstractContentStream_setLineDashPattern_Test {

    @Test
    public void happyPathSetLineDashPattern() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float[] pattern = new float[]{1.0f, 2.0f}; // valid dash pattern
        float phase = 0.0f; // valid phase
        Assertions.assertDoesNotThrow(() -> instance.setLineDashPattern(pattern, phase));
    }

    @Test
    public void edgeCaseEmptyPattern() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float[] pattern = new float[0]; // empty dash pattern
        float phase = 0.0f; // valid phase
        Assertions.assertDoesNotThrow(() -> instance.setLineDashPattern(pattern, phase));
    }

    @Test
    public void expectedExceptionIOException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float[] pattern = new float[]{1.0f, 2.0f}; // valid dash pattern
        float phase = 0.0f; // valid phase
        instance.close(); // close the stream to simulate IOException
        Assertions.assertThrows(IOException.class, () -> instance.setLineDashPattern(pattern, phase));
    }
}