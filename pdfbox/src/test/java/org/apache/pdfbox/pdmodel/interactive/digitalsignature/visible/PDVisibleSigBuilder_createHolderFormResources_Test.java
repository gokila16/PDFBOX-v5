package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDResources;

public class PDVisibleSigBuilder_createHolderFormResources_Test {

    @Test
    void shouldCreateAndSetHolderFormResources() throws Exception {
        // Setup
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();

        // Method calls
        instance.createHolderFormResources();
        PDResources actualResources = instance.getHolderFormResources(); // Assuming PDVisibleSigBuilder has a public getter for the set PDResources.

        // Assertions
        Assertions.assertNotNull(actualResources, "The holder form resources should not be null after creation.");
    }
}