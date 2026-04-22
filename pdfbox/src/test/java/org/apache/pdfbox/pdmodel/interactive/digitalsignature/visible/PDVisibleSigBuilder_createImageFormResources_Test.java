package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDResources;

public class PDVisibleSigBuilder_createImageFormResources_Test {

    @Test
    void createImageFormResourcesSuccessfully() throws Exception {
        // Setup
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();

        // Method calls and Assertions
        Assertions.assertDoesNotThrow(() -> instance.createImageFormResources());
    }
}