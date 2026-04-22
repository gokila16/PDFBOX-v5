package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDVisibleSigBuilder_createImageFormResources_Test {

    @Test
    void createsImageFormResourcesSuccessfully() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();

        // Assertions:
        org.junit.jupiter.api.Assertions.assertDoesNotThrow(() -> instance.createImageFormResources());
    }
}