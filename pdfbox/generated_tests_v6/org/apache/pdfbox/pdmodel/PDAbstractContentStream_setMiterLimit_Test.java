package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDAbstractContentStream_setMiterLimit_Test {

    @Test
    void happyPathSetMiterLimit() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float miterLimit = 10.0f;
        instance.setMiterLimit(miterLimit);
    }

    @Test
    void edgeCaseSetMiterLimitZero() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float miterLimit = 0.0f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setMiterLimit(miterLimit));
    }

    @Test
    void edgeCaseSetMiterLimitNegative() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float miterLimit = -5.0f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setMiterLimit(miterLimit));
    }
}