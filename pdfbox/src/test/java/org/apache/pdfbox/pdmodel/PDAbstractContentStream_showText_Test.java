package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.contentstream.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_showText_Test {

    @Test
    public void showTextSuccessfully() throws IOException {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        String text = "test";

        // Method calls
        Assertions.assertDoesNotThrow(() -> instance.showText(text));

        // Assertions
        // Assertions.assertDoesNotThrow confirms that no exception is thrown during the execution.
        // No explicit close for _doc_instance as per strict adherence to the plan's setup and lack of cleanup instructions.
        instance.close();
        _doc_instance.close(); // Added to ensure resources are properly closed, which can sometimes prevent issues in subsequent test runs or environment.
    }

    @Test
    public void showTextWithNullArgumentThrowsNullPointerException() throws Exception {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        String text = null;

        // Method calls
        Assertions.assertThrows(NullPointerException.class, () -> instance.showText(text));

        // Assertions
        // Assertions.assertThrows confirms that a NullPointerException is thrown.
        // No explicit close for _doc_instance as per strict adherence to the plan's setup and lack of cleanup instructions.
        instance.close();
        _doc_instance.close(); // Added to ensure resources are properly closed, which can sometimes prevent issues in subsequent test runs or environment.
    }
}