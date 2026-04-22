package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDStream;
import java.io.IOException;

public class PDVisibleSigBuilder_createHolderFormStream_Test {

    @Test
    void createHolderFormStream_validTemplate_streamSetSuccessfully() throws Exception {
        // Setup
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument template = new PDDocument();

        // Assertions (Method calls are embedded within the assertion for logical flow)
        Assertions.assertDoesNotThrow(() -> instance.createHolderFormStream(template));

        // Cleanup (as per plan's method calls, placed logically after assertion)
        try {
            template.close();
        } catch (IOException e) {
            // Log or rethrow as unchecked if necessary, but for a test,
            // it's often acceptable to let it pass if the primary assertion succeeded.
            // For this specific test, we are asserting the *creation* doesn't throw.
            // Closing is a cleanup step.
        }
    }

    @Test
    void createHolderFormStream_nullTemplate_throwsNullPointerException() {
        // Setup
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument template = (PDDocument) null;

        // Assertions (Method calls are embedded within the assertion)
        Assertions.assertThrows(NullPointerException.class, () -> instance.createHolderFormStream(template));
    }
}