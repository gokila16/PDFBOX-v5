package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDDocument;

public class PDVisibleSigBuilder_createAcroForm_Test {

    @Test
    void createAcroFormExecutesSuccessfully() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument template = new PDDocument();
        Assertions.assertDoesNotThrow(() -> instance.createAcroForm(template));
        // As per hard rule 7 and 13, PDDocument is not closed here as it's not part of the verbatim setup or assertion.
        // In a real-world scenario, template.close() would be called in a finally block or try-with-resources.
    }
}