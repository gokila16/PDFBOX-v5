package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_setStrokingColor_2_Test {

    @Test
    void setStrokingColor_validParameters_noExceptionThrown() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = 0.2f;
        float y = 0.8f;
        float k = 0.1f;
        try {
            Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(c, m, y, k));
        } finally {
            instance.close();
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColor_boundaryValues_noExceptionThrown() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.0f;
        float m = 1.0f;
        float y = 0.0f;
        float k = 1.0f;
        try {
            Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(c, m, y, k));
        } finally {
            instance.close();
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColor_cLessThanZero_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = -0.1f;
        float m = 0.5f;
        float y = 0.5f;
        float k = 0.5f;
        try {
            Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(c, m, y, k));
        } finally {
            instance.close();
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColor_cGreaterThanOne_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 1.1f;
        float m = 0.5f;
        float y = 0.5f;
        float k = 0.5f;
        try {
            Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(c, m, y, k));
        } finally {
            instance.close();
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColor_mLessThanZero_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = -0.1f;
        float y = 0.5f;
        float k = 0.5f;
        try {
            Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(c, m, y, k));
        } finally {
            instance.close();
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColor_mGreaterThanOne_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = 1.1f;
        float y = 0.5f;
        float k = 0.5f;
        try {
            Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(c, m, y, k));
        } finally {
            instance.close();
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColor_yLessThanZero_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = 0.5f;
        float y = -0.1f;
        float k = 0.5f;
        try {
            Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(c, m, y, k));
        } finally {
            instance.close();
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColor_yGreaterThanOne_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = 0.5f;
        float y = 1.1f;
        float k = 0.5f;
        try {
            Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(c, m, y, k));
        } finally {
            instance.close();
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColor_kLessThanZero_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = 0.5f;
        float y = 0.5f;
        float k = -0.1f;
        try {
            Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(c, m, y, k));
        } finally {
            instance.close();
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColor_kGreaterThanOne_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = 0.5f;
        float y = 0.5f;
        float k = 1.1f;
        try {
            Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(c, m, y, k));
        } finally {
            instance.close();
            _doc_instance.close();
        }
    }

    @Test
    void setStrokingColor_allParametersInvalid_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = -0.1f;
        float m = 1.1f;
        float y = -0.2f;
        float k = 1.2f;
        try {
            Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(c, m, y, k));
        } finally {
            instance.close();
            _doc_instance.close();
        }
    }
}