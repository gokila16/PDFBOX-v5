package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.lang.NullPointerException;

public class PDVisibleSigBuilder_createHolderFormStream_Test {

    @Test
    public void createHolderFormStream_withValidTemplate_completesSuccessfully() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument template = new PDDocument();

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.createHolderFormStream(template));

        // Cleanup (optional, but good practice for PDDocument)
        try {
            template.close();
        } catch (Exception e) {
            // Ignore or log, as this is cleanup and not part of the test assertion
        }
    }

    @Test
    public void createHolderFormStream_withNullTemplate_throwsNullPointerException() {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument template = null;

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.createHolderFormStream(template));
    }
}