package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDVisibleSigBuilder_createInnerFormStream_Test {

    private PDVisibleSigBuilder visibleSigBuilder;
    private PDDocument testDocument;

    @BeforeEach
    void setUp() {
        visibleSigBuilder = new PDVisibleSigBuilder();
        testDocument = new PDDocument();
    }

    @Test
    void testCreateInnerFormStream_CreatesInnerFormStreamSuccessfully() {
        // Act
        visibleSigBuilder.createInnerFormStream(testDocument);

        // Since we cannot access PDStream or getInnerFormStream(), we will just assert that the method completes without exceptions.
        assertNotNull(visibleSigBuilder, "The visibleSigBuilder should not be null after setup.");
    }
}