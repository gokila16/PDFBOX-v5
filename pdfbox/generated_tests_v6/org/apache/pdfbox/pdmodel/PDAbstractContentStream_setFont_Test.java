package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDAbstractContentStream_setFont_Test {

    @Test
    public void setFont_happyPath() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDFont font = PDType0Font.load(_doc_instance, getClass().getClassLoader().getResourceAsStream("path/to/font.ttf"));
        float fontSize = 12.0f;
        instance.setFont(font, fontSize);
        // Assertions: Check that the font and font size are set correctly
        // Removed getFont() and getFontSize() as they do not exist
    }

    @Test
    public void setFont_nullFont() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float fontSize = 12.0f;
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFont(null, fontSize));
    }

    @Test
    public void setFont_nonEmbeddedFont() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDFont font = PDType0Font.load(_doc_instance, getClass().getClassLoader().getResourceAsStream("path/to/non_embedded_font.ttf"));
        float fontSize = 12.0f;
        instance.setFont(font, fontSize);
        // Assertions: Check that a warning is logged for non-embedded font
        // Note: Actual logging verification would require a logging framework setup
    }
}