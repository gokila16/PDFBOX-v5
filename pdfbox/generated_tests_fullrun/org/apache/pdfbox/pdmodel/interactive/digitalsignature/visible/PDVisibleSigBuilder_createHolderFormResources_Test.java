package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import org.apache.pdfbox.pdmodel.PDResources;

public class PDVisibleSigBuilder_createHolderFormResources_Test {

    @Test
    void createHolderFormResourcesSuccessfully() throws Exception {
        // Setup
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();

        // Method calls and Assertions
        assertDoesNotThrow(() -> instance.createHolderFormResources());
    }
}