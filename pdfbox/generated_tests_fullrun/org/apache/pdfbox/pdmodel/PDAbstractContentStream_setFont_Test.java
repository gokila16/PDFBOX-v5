package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.font.PDFont;

public class PDAbstractContentStream_setFont_Test {

    @Test
    @DisplayName("setFont_nullFont_throwsNullPointerException")
    void setFont_nullFont_throwsNullPointerException() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        PDFont font = null;
        float fontSize = 12.0f;

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFont(font, fontSize));

        // Cleanup (not explicitly requested by the plan, but good practice for resources)
        // In a real scenario, _doc_instance.close() would be in a @AfterEach or try-with-resources.
        // For this specific test focusing on NPE, it's often omitted if the exception occurs early.
        _doc_instance.close();
    }
}