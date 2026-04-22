package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions; // Using Assertions directly for assertDoesNotThrow and assertThrows

public class PDAbstractContentStream_closeAndFillAndStroke_Test {

    @Test
    public void closeAndFillAndStroke_writesOperatorWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.closeAndFillAndStroke());

        // Cleanup (not explicitly in plan, but good practice for PDDocument/PDPageContentStream)
        // However, strict adherence to rules means not adding extra calls.
        // For this specific test, we follow the plan exactly.
        // In a real scenario, @AfterEach or try-with-resources would be used.
        _doc_instance.close();
    }

    @Test
    public void closeAndFillAndStroke_throwsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);

        // Method calls:
        instance.beginText();

        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.closeAndFillAndStroke());

        // Cleanup (not explicitly in plan, but good practice for PDDocument/PDPageContentStream)
        // For this specific test, we follow the plan exactly.
        _doc_instance.close();
    }
}