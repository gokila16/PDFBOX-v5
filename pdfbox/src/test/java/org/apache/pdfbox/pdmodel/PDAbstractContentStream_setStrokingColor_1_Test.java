package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.contentstream.operator.OperatorName;

public class PDAbstractContentStream_setStrokingColor_1_Test {

    @Test
    void setStrokingColor_validRGB_allZeros() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(0.0f, 0.0f, 0.0f));
        
        // Clean up
        instance.close();
        _doc_instance.close();
    }

    @Test
    void setStrokingColor_validRGB_allOnes() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(1.0f, 1.0f, 1.0f));

        // Clean up
        instance.close();
        _doc_instance.close();
    }

    @Test
    void setStrokingColor_validRGB_midRange() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Assertions
        Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(0.5f, 0.25f, 0.75f));

        // Clean up
        instance.close();
        _doc_instance.close();
    }

    @Test
    void setStrokingColor_invalidR_lessThanZero() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls and Assertions
        float r = -0.1f;
        float g = 0.5f;
        float b = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(r, g, b));

        // Clean up
        instance.close();
        _doc_instance.close();
    }

    @Test
    void setStrokingColor_invalidR_greaterThanOne() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls and Assertions
        float r = 1.1f;
        float g = 0.5f;
        float b = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(r, g, b));

        // Clean up
        instance.close();
        _doc_instance.close();
    }

    @Test
    void setStrokingColor_invalidG_lessThanZero() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls and Assertions
        float r = 0.5f;
        float g = -0.1f;
        float b = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(r, g, b));

        // Clean up
        instance.close();
        _doc_instance.close();
    }

    @Test
    void setStrokingColor_invalidG_greaterThanOne() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls and Assertions
        float r = 0.5f;
        float g = 1.1f;
        float b = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(r, g, b));

        // Clean up
        instance.close();
        _doc_instance.close();
    }

    @Test
    void setStrokingColor_invalidB_lessThanZero() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls and Assertions
        float r = 0.5f;
        float g = 0.5f;
        float b = -0.1f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(r, g, b));

        // Clean up
        instance.close();
        _doc_instance.close();
    }

    @Test
    void setStrokingColor_invalidB_greaterThanOne() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls and Assertions
        float r = 0.5f;
        float g = 0.5f;
        float b = 1.1f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(r, g, b));

        // Clean up
        instance.close();
        _doc_instance.close();
    }
}