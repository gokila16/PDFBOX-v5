package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;

public class PDAbstractContentStream_setNonStrokingColor_3_Test {

    @Test
    void setNonStrokingColor_validValue_setsColorSpace() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float g = 0.5f;

        instance.setNonStrokingColor(g);
        Assertions.assertEquals(PDDeviceGray.INSTANCE, instance.getNonStrokingColorSpace());
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_valueLessThanZero_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float g = -0.1f;

        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(g));
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_valueGreaterThanOne_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float g = 1.1f;

        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setNonStrokingColor(g));
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_boundaryValueZero_setsColorSpace() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float g = 0.0f;

        instance.setNonStrokingColor(g);
        Assertions.assertEquals(PDDeviceGray.INSTANCE, instance.getNonStrokingColorSpace());
        _doc_instance.close();
    }

    @Test
    void setNonStrokingColor_boundaryValueOne_setsColorSpace() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float g = 1.0f;

        instance.setNonStrokingColor(g);
        Assertions.assertEquals(PDDeviceGray.INSTANCE, instance.getNonStrokingColorSpace());
        _doc_instance.close();
    }
}