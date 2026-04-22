package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.lang.IllegalArgumentException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;

public class PDAbstractContentStream_setLineJoinStyle_Test {

    @Test
    @DisplayName("setLineJoinStyle_validInputZero_noExceptionThrown")
    void setLineJoinStyle_validInputZero_noExceptionThrown() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.setLineJoinStyle(0));
        instance.close();
        _doc_instance.close();
    }

    @Test
    @DisplayName("setLineJoinStyle_validInputOne_noExceptionThrown")
    void setLineJoinStyle_validInputOne_noExceptionThrown() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.setLineJoinStyle(1));
        instance.close();
        _doc_instance.close();
    }

    @Test
    @DisplayName("setLineJoinStyle_validInputTwo_noExceptionThrown")
    void setLineJoinStyle_validInputTwo_noExceptionThrown() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.setLineJoinStyle(2));
        instance.close();
        _doc_instance.close();
    }

    @Test
    @DisplayName("setLineJoinStyle_invalidInputNegative_throwsIllegalArgumentException")
    void setLineJoinStyle_invalidInputNegative_throwsIllegalArgumentException() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Assertions
        IllegalArgumentException thrown = Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setLineJoinStyle(-1));
        Assertions.assertEquals("Error: unknown value for line join style", thrown.getMessage());
        instance.close();
        _doc_instance.close();
    }

    @Test
    @DisplayName("setLineJoinStyle_invalidInputGreaterThanTwo_throwsIllegalArgumentException")
    void setLineJoinStyle_invalidInputGreaterThanTwo_throwsIllegalArgumentException() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Assertions
        IllegalArgumentException thrown = Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setLineJoinStyle(3));
        Assertions.assertEquals("Error: unknown value for line join style", thrown.getMessage());
        instance.close();
        _doc_instance.close();
    }
}