package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_setLineDashPattern_Test {

    @Test
    void setLineDashPattern_emptyPattern_noException() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float[] pattern = new float[0];
        float phase = 0.0f;
        Assertions.assertDoesNotThrow(() -> instance.setLineDashPattern(pattern, phase));
    }

    @Test
    void setLineDashPattern_nonEmptyPattern_noException() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float[] pattern = new float[]{1.0f, 2.0f};
        float phase = 5.0f;
        Assertions.assertDoesNotThrow(() -> instance.setLineDashPattern(pattern, phase));
    }

    @Test
    void setLineDashPattern_closedStream_throwsIOException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float[] pattern = new float[]{1.0f};
        float phase = 0.0f;
        try {
            instance.close();
        } catch (IOException e) {
            // This close might throw an exception, but the test is about setLineDashPattern after close
            // For this test, we just need the stream to be closed.
        }
        Assertions.assertThrows(IOException.class, () -> instance.setLineDashPattern(pattern, phase));
    }
}