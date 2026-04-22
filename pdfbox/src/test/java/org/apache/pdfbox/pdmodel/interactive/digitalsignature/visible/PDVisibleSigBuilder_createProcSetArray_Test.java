package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_createProcSetArray_Test {

    @Test
    void createProcSetArraySuccessfullyExecutes() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.createProcSetArray());
    }
}