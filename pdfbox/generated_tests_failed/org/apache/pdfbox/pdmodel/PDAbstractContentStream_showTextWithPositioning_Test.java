package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import java.lang.Float;
import java.lang.IllegalArgumentException;
import java.lang.Object;
import java.lang.String;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream; // Corrected import
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_showTextWithPositioning_Test {

    @Test
    public void showTextWithPositioning_emptyArray() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Object[] textWithPositioningArray = new Object[0];
        instance.beginText(); // Added to set the content stream into text mode
        Assertions.assertDoesNotThrow(() -> instance.showTextWithPositioning(textWithPositioningArray));
        instance.endText(); // Added to end the text mode
        _doc_instance.close();
    }

    @Test
    public void showTextWithPositioning_arrayWithStrings() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Object[] textWithPositioningArray = new Object[]{"Hello", "World"};
        instance.beginText(); // Added to set the content stream into text mode
        Assertions.assertDoesNotThrow(() -> instance.showTextWithPositioning(textWithPositioningArray));
        instance.endText(); // Added to end the text mode
        _doc_instance.close();
    }

    @Test
    public void showTextWithPositioning_arrayWithFloats() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Object[] textWithPositioningArray = new Object[]{10.5f, -5.0f};
        instance.beginText(); // Added to set the content stream into text mode
        Assertions.assertDoesNotThrow(() -> instance.showTextWithPositioning(textWithPositioningArray));
        instance.endText(); // Added to end the text mode
        _doc_instance.close();
    }

    @Test
    public void showTextWithPositioning_arrayWithMixedStringsAndFloats() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Object[] textWithPositioningArray = new Object[]{"First", 10.0f, "Second", -2.5f, "Third"};
        instance.beginText(); // Added to set the content stream into text mode
        Assertions.assertDoesNotThrow(() -> instance.showTextWithPositioning(textWithPositioningArray));
        instance.endText(); // Added to end the text mode
        _doc_instance.close();
    }

    @Test
    public void showTextWithPositioning_arrayWithInvalidType() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Object[] textWithPositioningArray = new Object[]{"Valid", 10.0f, 123, "Invalid"}; // 123 is an Integer
        instance.beginText(); // Added to set the content stream into text mode
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.showTextWithPositioning(textWithPositioningArray));
        instance.endText(); // Added to end the text mode
        _doc_instance.close();
    }

    @Test
    public void showTextWithPositioning_arrayWithNullElement() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Object[] textWithPositioningArray = new Object[]{"Valid", null, "Invalid"};
        instance.beginText(); // Added to set the content stream into text mode
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.showTextWithPositioning(textWithPositioningArray));
        instance.endText(); // Added to end the text mode
        _doc_instance.close();
    }
}