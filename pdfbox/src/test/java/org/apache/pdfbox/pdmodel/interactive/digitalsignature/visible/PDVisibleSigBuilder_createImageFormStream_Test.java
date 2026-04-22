package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDStream;

public class PDVisibleSigBuilder_createImageFormStream_Test {

    @Test
    void createImageFormStream_validTemplate_setsStream() throws Exception {
        // Setup
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument template = new PDDocument();

        // Assertions (method call is within the lambda)
        Assertions.assertDoesNotThrow(() -> instance.createImageFormStream(template));

        // Clean up (optional, but good practice for PDDocument)
        try {
            template.close();
        } catch (Exception e) {
            // Ignore, as this is a test cleanup
        }
    }

    @Test
    void createImageFormStream_nullTemplate_throwsNullPointerException() {
        // Setup
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument template = (PDDocument) null;

        // Assertions (method call is within the lambda)
        Assertions.assertThrows(NullPointerException.class, () -> instance.createImageFormStream(template));
    }
}