package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.lang.IllegalArgumentException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_setNonStrokingColor_1_Test {

    @Test
    void setNonStrokingColor_shouldNotThrowException_whenAllParametersAreZero() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 0.0f;
        float g = 0.0f;
        float b = 0.0f;

        // Method calls
        instance.setNonStrokingColor(r, g, b);

        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(r, g, b));

        // Cleanup (important for PDDocument to avoid resource leaks)
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_shouldNotThrowException_whenAllParametersAreOne() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 1.0f;
        float g = 1.0f;
        float b = 1.0f;

        // Method calls
        instance.setNonStrokingColor(r, g, b);

        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(r, g, b));

        // Cleanup
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_shouldNotThrowException_whenAllParametersAreMidRange() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 0.5f;
        float g = 0.5f;
        float b = 0.5f;

        // Method calls
        instance.setNonStrokingColor(r, g, b);

        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(r, g, b));

        // Cleanup
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_shouldThrowIllegalArgumentException_whenRIsLessThanZero() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = -0.1f;
        float g = 0.5f;
        float b = 0.5f;

        // Method calls (actual call is within assertThrows lambda)

        // Assertions
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(r, g, b));

        // Cleanup
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_shouldThrowIllegalArgumentException_whenRIsGreaterThanOne() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 1.1f;
        float g = 0.5f;
        float b = 0.5f;

        // Method calls (actual call is within assertThrows lambda)

        // Assertions
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(r, g, b));

        // Cleanup
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_shouldThrowIllegalArgumentException_whenGIsLessThanZero() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 0.5f;
        float g = -0.1f;
        float b = 0.5f;

        // Method calls (actual call is within assertThrows lambda)

        // Assertions
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(r, g, b));

        // Cleanup
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_shouldThrowIllegalArgumentException_whenGIsGreaterThanOne() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 0.5f;
        float g = 1.1f;
        float b = 0.5f;

        // Method calls (actual call is within assertThrows lambda)

        // Assertions
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(r, g, b));

        // Cleanup
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_shouldThrowIllegalArgumentException_whenBIsLessThanZero() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 0.5f;
        float g = 0.5f;
        float b = -0.1f;

        // Method calls (actual call is within assertThrows lambda)

        // Assertions
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(r, g, b));

        // Cleanup
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_shouldThrowIllegalArgumentException_whenBIsGreaterThanOne() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 0.5f;
        float g = 0.5f;
        float b = 1.1f;

        // Method calls (actual call is within assertThrows lambda)

        // Assertions
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(r, g, b));

        // Cleanup
        _doc_instance.close();
    }
}