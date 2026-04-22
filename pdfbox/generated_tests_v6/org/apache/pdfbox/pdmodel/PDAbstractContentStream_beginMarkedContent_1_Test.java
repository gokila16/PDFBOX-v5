package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDAbstractContentStream_beginMarkedContent_1_Test {

    @Test
    void beginMarkedContent_happyPath() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        COSName tag = new COSName("Tag"); // Create a new instance of COSName with a valid string
        int mcid = 0;
        Assertions.assertDoesNotThrow(() -> instance.beginMarkedContent(tag, mcid));
    }

    @Test
    void beginMarkedContent_negativeMcid() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        COSName tag = new COSName("Tag"); // Create a new instance of COSName with a valid string
        int mcid = -1;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.beginMarkedContent(tag, mcid));
    }

    @Test
    void beginMarkedContent_nullTag() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        COSName tag = (COSName) null; // Cast null to COSName
        int mcid = 0;
        Assertions.assertThrows(NullPointerException.class, () -> instance.beginMarkedContent(tag, mcid));
    }
}