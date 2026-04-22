package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.contentstream.operator.OperatorName;

public class PDAbstractContentStream_showTextWithPositioning_Test {

    @Test
    public void showTextWithPositioning_happyPath() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        instance.beginText(); // Added this line to fix the error
        instance.setFont(PDType0Font.load(_doc_instance, new ByteArrayInputStream(new byte[0])), 12); // Set a font before showing text
        Object[] textWithPositioningArray = new Object[]{"Hello", 100f, "World", -50f};
        Assertions.assertDoesNotThrow(() -> instance.showTextWithPositioning(textWithPositioningArray));
        instance.endText(); // End the text after usage
    }

    @Test
    public void showTextWithPositioning_invalidType() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        instance.beginText(); // Added this line to fix the error
        instance.setFont(PDType0Font.load(_doc_instance, new ByteArrayInputStream(new byte[0])), 12); // Set a font before showing text
        Object[] textWithPositioningArray = new Object[]{"Hello", 100f, 42, "World"};
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.showTextWithPositioning(textWithPositioningArray));
        instance.endText(); // End the text after usage
    }

    @Test
    public void showTextWithPositioning_emptyArray() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDPageContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        instance.beginText(); // Added this line to fix the error
        instance.setFont(PDType0Font.load(_doc_instance, new ByteArrayInputStream(new byte[0])), 12); // Set a font before showing text
        Object[] textWithPositioningArray = new Object[0];
        Assertions.assertDoesNotThrow(() -> instance.showTextWithPositioning(textWithPositioningArray));
        instance.endText(); // End the text after usage
    }
}