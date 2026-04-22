package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_createTemplate_Test {

    @Test
    void createsTemplateSuccessfully() throws IOException {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDPage page = new PDPage();

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.createTemplate(page));
    }

    @Test
    void throwsNullPointerExceptionWhenPageIsNull() {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDPage page = (PDPage) null;

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.createTemplate(page));
    }
}