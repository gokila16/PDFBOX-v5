package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_restoreGraphicsState_Test {

    @Test
    void restoreGraphicsState_inTextMode_throwsIllegalStateException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        instance.beginText();
        Assertions.assertThrows(IllegalStateException.class, () -> instance.restoreGraphicsState());
        instance.close();
        _doc_instance.close();
    }

    @Test
    void restoreGraphicsState_emptyStacks_noException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // Stacks are empty by default, inTextMode is false by default.
        Assertions.assertDoesNotThrow(() -> instance.restoreGraphicsState());
        instance.close();
        _doc_instance.close();
    }

    @Test
    void restoreGraphicsState_allStacksPopulated_noException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        instance.saveGraphicsState(); // This action pushes to fontStack, strokingColorSpaceStack, and nonStrokingColorSpaceStack.
        Assertions.assertDoesNotThrow(() -> instance.restoreGraphicsState());
        instance.close();
        _doc_instance.close();
    }
}