package org.apache.pdfbox.pdmodel.common.filespecification;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDComplexFileSpecification_getEmbeddedFileDos_Test {

    private PDComplexFileSpecification fileSpecification;

    @BeforeEach
    void setUp() {
        fileSpecification = new PDComplexFileSpecification();
    }

    @Test
    void testGetEmbeddedFileDos_ReturnsNull_WhenNoCOSStreamIsPresent() {
        // Act
        PDEmbeddedFile embeddedFile = fileSpecification.getEmbeddedFileDos();

        // Assert
        assertNull(embeddedFile, "Expected null to be returned when no COSStream is present.");
    }
}