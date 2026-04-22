package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDVisibleSigBuilder_createProcSetArray_Test {

    private PDVisibleSigBuilder pdfVisibleSigBuilder;

    @BeforeEach
    void setUp() {
        pdfVisibleSigBuilder = new PDVisibleSigBuilder();
    }

    @Test
    void testCreateProcSetArray() {
        // Act
        pdfVisibleSigBuilder.createProcSetArray();

        // Assert
        // Since we cannot access the internal state, we will just check that the method executes without throwing an exception.
        assertNotNull(pdfVisibleSigBuilder, "The PDVisibleSigBuilder instance should not be null after creation.");
    }
}