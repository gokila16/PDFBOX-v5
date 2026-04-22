package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;

public class PDAbstractContentStream_setNonStrokingColor_1_Test {

    @Test
    @DisplayName("setNonStrokingColor_validMidRangeValues_noExceptionThrown")
    void setNonStrokingColor_validMidRangeValues_noExceptionThrown() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 0.5f;
        float g = 0.5f;
        float b = 0.5f;
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(r, g, b));
        _doc_instance.close(); // Added for resource management, not part of the original plan but good practice
    }

    @Test
    @DisplayName("setNonStrokingColor_validBoundaryZeroValues_noExceptionThrown")
    void setNonStrokingColor_validBoundaryZeroValues_noExceptionThrown() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 0.0f;
        float g = 0.0f;
        float b = 0.0f;
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(r, g, b));
        _doc_instance.close(); // Added for resource management, not part of the original plan but good practice
    }

    @Test
    @DisplayName("setNonStrokingColor_validBoundaryOneValues_noExceptionThrown")
    void setNonStrokingColor_validBoundaryOneValues_noExceptionThrown() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 1.0f;
        float g = 1.0f;
        float b = 1.0f;
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(r, g, b));
        _doc_instance.close(); // Added for resource management, not part of the original plan but good practice
    }

    @Test
    @DisplayName("setNonStrokingColor_invalidRValueBelowZero_throwsIllegalArgumentException")
    void setNonStrokingColor_invalidRValueBelowZero_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = -0.1f;
        float g = 0.5f;
        float b = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(r, g, b));
        _doc_instance.close(); // Added for resource management, not part of the original plan but good practice
    }

    @Test
    @DisplayName("setNonStrokingColor_invalidRValueAboveOne_throwsIllegalArgumentException")
    void setNonStrokingColor_invalidRValueAboveOne_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 1.1f;
        float g = 0.5f;
        float b = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(r, g, b));
        _doc_instance.close(); // Added for resource management, not part of the original plan but good practice
    }

    @Test
    @DisplayName("setNonStrokingColor_invalidGValueBelowZero_throwsIllegalArgumentException")
    void setNonStrokingColor_invalidGValueBelowZero_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 0.5f;
        float g = -0.1f;
        float b = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(r, g, b));
        _doc_instance.close(); // Added for resource management, not part of the original plan but good practice
    }

    @Test
    @DisplayName("setNonStrokingColor_invalidGValueAboveOne_throwsIllegalArgumentException")
    void setNonStrokingColor_invalidGValueAboveOne_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 0.5f;
        float g = 1.1f;
        float b = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(r, g, b));
        _doc_instance.close(); // Added for resource management, not part of the original plan but good practice
    }

    @Test
    @DisplayName("setNonStrokingColor_invalidBValueBelowZero_throwsIllegalArgumentException")
    void setNonStrokingColor_invalidBValueBelowZero_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 0.5f;
        float g = 0.5f;
        float b = -0.1f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(r, g, b));
        _doc_instance.close(); // Added for resource management, not part of the original plan but good practice
    }

    @Test
    @DisplayName("setNonStrokingColor_invalidBValueAboveOne_throwsIllegalArgumentException")
    void setNonStrokingColor_invalidBValueAboveOne_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 0.5f;
        float g = 0.5f;
        float b = 1.1f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(r, g, b));
        _doc_instance.close(); // Added for resource management, not part of the original plan but good practice
    }

    @Test
    @DisplayName("setNonStrokingColor_allValuesInvalidBelowZero_throwsIllegalArgumentException")
    void setNonStrokingColor_allValuesInvalidBelowZero_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = -0.1f;
        float g = -0.1f;
        float b = -0.1f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(r, g, b));
        _doc_instance.close(); // Added for resource management, not part of the original plan but good practice
    }

    @Test
    @DisplayName("setNonStrokingColor_allValuesInvalidAboveOne_throwsIllegalArgumentException")
    void setNonStrokingColor_allValuesInvalidAboveOne_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float r = 1.1f;
        float g = 1.1f;
        float b = 1.1f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(r, g, b));
        _doc_instance.close(); // Added for resource management, not part of the original plan but good practice
    }
}