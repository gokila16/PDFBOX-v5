package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class PDVisibleSigBuilder_createImageFormResources_Test {

    private PDVisibleSigBuilder pdfVisibleSigBuilder;

    @BeforeEach
    void setUp() {
        pdfVisibleSigBuilder = new PDVisibleSigBuilder();
    }

    @Test
    void testCreateImageFormResources() {
        // Act & Assert
        assertDoesNotThrow(() -> pdfVisibleSigBuilder.createImageFormResources(), 
            "createImageFormResources should not throw an exception.");
    }
}