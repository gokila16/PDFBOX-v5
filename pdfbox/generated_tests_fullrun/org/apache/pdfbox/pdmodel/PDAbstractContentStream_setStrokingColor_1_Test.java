package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDAbstractContentStream_setStrokingColor_1_Test {

    @Test
    void setStrokingColorValidMidRange() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        try {
            float r = 0.5f;
            float g = 0.5f;
            float b = 0.5f;

            assertDoesNotThrow(() -> instance.setStrokingColor(r, g, b));
        } finally {
            if (instance instanceof PDPageContentStream) {
                ((PDPageContentStream) instance).close();
            }
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColorValidMinRange() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        try {
            float r = 0.0f;
            float g = 0.0f;
            float b = 0.0f;

            assertDoesNotThrow(() -> instance.setStrokingColor(r, g, b));
        } finally {
            if (instance instanceof PDPageContentStream) {
                ((PDPageContentStream) instance).close();
            }
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColorValidMaxRange() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        try {
            float r = 1.0f;
            float g = 1.0f;
            float b = 1.0f;

            assertDoesNotThrow(() -> instance.setStrokingColor(r, g, b));
        } finally {
            if (instance instanceof PDPageContentStream) {
                ((PDPageContentStream) instance).close();
            }
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColorInvalidRTooLow() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        try {
            float r = -0.1f;
            float g = 0.5f;
            float b = 0.5f;

            assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(r, g, b));
        } finally {
            if (instance instanceof PDPageContentStream) {
                ((PDPageContentStream) instance).close();
            }
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColorInvalidRTooHigh() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        try {
            float r = 1.1f;
            float g = 0.5f;
            float b = 0.5f;

            assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(r, g, b));
        } finally {
            if (instance instanceof PDPageContentStream) {
                ((PDPageContentStream) instance).close();
            }
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColorInvalidGTooLow() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        try {
            float r = 0.5f;
            float g = -0.1f;
            float b = 0.5f;

            assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(r, g, b));
        } finally {
            if (instance instanceof PDPageContentStream) {
                ((PDPageContentStream) instance).close();
            }
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColorInvalidBTooHigh() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        try {
            float r = 0.5f;
            float g = 0.5f;
            float b = 1.1f;

            assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(r, g, b));
        } finally {
            if (instance instanceof PDPageContentStream) {
                ((PDPageContentStream) instance).close();
            }
            _doc_instance.close();
        }
    }
}