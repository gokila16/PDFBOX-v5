package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDResources;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_createInnerFormResource_Test {

    @Test
    void createInnerFormResource_shouldCreateAndSetResourcesSuccessfully() throws Exception {
        // Setup: PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();

        // Assertions: Assertions.assertDoesNotThrow(() -> instance.createInnerFormResource())
        Assertions.assertDoesNotThrow(() -> instance.createInnerFormResource());
    }
}