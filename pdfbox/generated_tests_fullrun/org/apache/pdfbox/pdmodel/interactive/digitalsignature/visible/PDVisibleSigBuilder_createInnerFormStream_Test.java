package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;

public class PDVisibleSigBuilder_createInnerFormStream_Test {

    @Test
    void createInnerFormStream_validTemplate_noExceptionThrown() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument template = new PDDocument();
        Assertions.assertDoesNotThrow(() -> instance.createInnerFormStream(template));
        try {
            template.close();
        } catch (java.io.IOException e) {
            // Ignore, or log if necessary, as this is cleanup after the test
        }
    }

    @Test
    void createInnerFormStream_nullTemplate_throwsNullPointerException() {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        Assertions.assertThrows(NullPointerException.class, () -> instance.createInnerFormStream((PDDocument) null));
    }
}