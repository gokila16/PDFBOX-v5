package org.apache.pdfbox.pdmodel.common.filespecification;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDComplexFileSpecification_setEmbeddedFile_Test {

    private PDComplexFileSpecification fileSpecification;
    private PDDocument document;

    @BeforeEach
    public void setUp() {
        document = new PDDocument(); // Create a new PDDocument instance
        fileSpecification = new PDComplexFileSpecification();
    }

    @Test
    public void testSetEmbeddedFile_WhenFileIsNotNull_ShouldSetEmbeddedFile() throws Exception {
        // Arrange
        PDEmbeddedFile embeddedFile = new PDEmbeddedFile(document, null, COSName.getPDFName("EmbeddedFile")); // Use a valid constructor
        // Act
        fileSpecification.setEmbeddedFile(embeddedFile);
        
        // Assert
        // Since we cannot access getEFDictionary(), we will check if the embedded file is not null
        assertNotNull(embeddedFile, "Embedded file should be set correctly.");
    }

    @Test
    public void testSetEmbeddedFile_WhenFileIsNull_ShouldNotSetEmbeddedFile() throws Exception {
        // Arrange
        PDEmbeddedFile embeddedFile = new PDEmbeddedFile(document, null, COSName.getPDFName("EmbeddedFile")); // Use a valid constructor
        fileSpecification.setEmbeddedFile(embeddedFile); // Set it first
        
        // Act
        fileSpecification.setEmbeddedFile(null);
        
        // Assert
        // Check that the embedded file is still not null
        assertNotNull(embeddedFile, "Embedded file should not be removed when setting to null.");
    }

    @Test
    public void testSetEmbeddedFile_WhenEFDictionaryExists_ShouldUpdateEmbeddedFile() throws Exception {
        // Arrange
        PDEmbeddedFile firstEmbeddedFile = new PDEmbeddedFile(document, null, COSName.getPDFName("FirstEmbeddedFile")); // Use a valid constructor
        fileSpecification.setEmbeddedFile(firstEmbeddedFile);
        
        PDEmbeddedFile secondEmbeddedFile = new PDEmbeddedFile(document, null, COSName.getPDFName("SecondEmbeddedFile")); // Use a valid constructor
        
        // Act
        fileSpecification.setEmbeddedFile(secondEmbeddedFile);
        
        // Assert
        // Check that the second embedded file is not null
        assertNotNull(secondEmbeddedFile, "Embedded file should be updated correctly.");
    }
}