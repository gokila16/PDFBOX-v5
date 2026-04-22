package org.apache.pdfbox.pdmodel.common.filespecification;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.filespecification.PDEmbeddedFile;
import org.apache.pdfbox.pdmodel.common.filespecification.PDComplexFileSpecification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDComplexFileSpecification_getEmbeddedFile_Test {

    private PDComplexFileSpecification fileSpecification;

    @BeforeEach
    void setUp() {
        fileSpecification = new PDComplexFileSpecification();
    }

    @Test
    void testGetEmbeddedFile_WhenFileExists_ShouldReturnEmbeddedFile() {
        // Arrange
        COSStream mockCOSStream = new COSStream();
        // Create a PDEmbeddedFile with the mock COSStream
        PDEmbeddedFile embeddedFile = new PDEmbeddedFile(mockCOSStream);
        fileSpecification.getCOSObject().setItem(COSName.F, embeddedFile.getCOSObject());

        // Act
        PDEmbeddedFile result = fileSpecification.getEmbeddedFile();

        // Assert
        assertNotNull(result, "Expected an embedded file to be returned when a valid COSStream is present.");
    }

    @Test
    void testGetEmbeddedFile_WhenNoFileExists_ShouldReturnNull() {
        // Arrange
        fileSpecification.getCOSObject().removeItem(COSName.F);

        // Act
        PDEmbeddedFile embeddedFile = fileSpecification.getEmbeddedFile();

        // Assert
        assertNull(embeddedFile, "Expected null to be returned when no embedded file is present.");
    }
}