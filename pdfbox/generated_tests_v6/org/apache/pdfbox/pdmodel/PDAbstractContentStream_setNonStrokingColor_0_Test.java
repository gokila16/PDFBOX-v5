package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.PDPageContentStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class PDAbstractContentStream_setNonStrokingColor_0_Test {

    @Test
    void testSetNonStrokingColorWithValidColor() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDColor color = new PDColor(new float[]{1.0f, 0.0f, 0.0f}, PDDeviceRGB.INSTANCE);
        instance.setNonStrokingColor(color);
        // TODO: Add assertions to verify the state of the content stream after setting the color.
    }

    @Test
    void testSetNonStrokingColorWithDifferentColorSpace() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDColor color1 = new PDColor(new float[]{0.0f, 1.0f, 0.0f}, PDDeviceRGB.INSTANCE);
        PDColor color2 = new PDColor(new float[]{0.0f, 0.0f, 1.0f}, PDDeviceRGB.INSTANCE);
        instance.setNonStrokingColor(color1);
        instance.setNonStrokingColor(color2);
        // TODO: Add assertions to verify that the correct operators were written for the color space change.
    }

    @Test
    void testSetNonStrokingColorThrowsIOException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDColor color = new PDColor((float[]) null, (PDColorSpace) null); // TODO: Define a scenario that causes an IOException.
        Assertions.assertThrows(IOException.class, () -> instance.setNonStrokingColor(color));
    }
}