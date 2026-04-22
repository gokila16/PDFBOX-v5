package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.lang.IllegalArgumentException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_setNonStrokingColor_2_Test {

    @Test
    void setNonStrokingColor_allParametersValid_noExceptionThrown() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = 0.5f;
        float y = 0.5f;
        float k = 0.5f;
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(c, m, y, k));
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_boundaryValuesZeroAndOne_noExceptionThrown() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.0f;
        float m = 1.0f;
        float y = 0.0f;
        float k = 1.0f;
        Assertions.assertDoesNotThrow(() -> instance.setNonStrokingColor(c, m, y, k));
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_cLessThanZero_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = -0.1f;
        float m = 0.5f;
        float y = 0.5f;
        float k = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(c, m, y, k));
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_cGreaterThanOne_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 1.1f;
        float m = 0.5f;
        float y = 0.5f;
        float k = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(c, m, y, k));
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_mLessThanZero_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = -0.1f;
        float y = 0.5f;
        float k = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(c, m, y, k));
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_mGreaterThanOne_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = 1.1f;
        float y = 0.5f;
        float k = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(c, m, y, k));
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_yLessThanZero_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = 0.5f;
        float y = -0.1f;
        float k = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(c, m, y, k));
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_yGreaterThanOne_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = 0.5f;
        float y = 1.1f;
        float k = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(c, m, y, k));
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_kLessThanZero_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = 0.5f;
        float y = 0.5f;
        float k = -0.1f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(c, m, y, k));
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_kGreaterThanOne_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = 0.5f;
        float m = 0.5f;
        float y = 0.5f;
        float k = 1.1f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(c, m, y, k));
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_multipleParametersInvalid_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float c = -0.1f;
        float m = 1.1f;
        float y = 0.5f;
        float k = 0.5f;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(c, m, y, k));
        _doc_instance.close();
    }
}