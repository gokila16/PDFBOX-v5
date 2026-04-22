package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.geom.AffineTransform;

class PDVisibleSigBuilder_createAffineTransform_Test {

    private PDVisibleSigBuilder pdfVisibleSigBuilder;

    @BeforeEach
    void setUp() {
        pdfVisibleSigBuilder = new PDVisibleSigBuilder();
    }

    @Test
    void testCreateAffineTransform_doesNotThrowException() {
        // Arrange
        AffineTransform expectedTransform = new AffineTransform(1.0, 0.0, 0.0, 1.0, 100.0, 200.0);

        // Act
        pdfVisibleSigBuilder.createAffineTransform(expectedTransform);

        // Assert
        // Since we cannot retrieve the AffineTransform, we will just ensure that no exceptions are thrown.
    }
}