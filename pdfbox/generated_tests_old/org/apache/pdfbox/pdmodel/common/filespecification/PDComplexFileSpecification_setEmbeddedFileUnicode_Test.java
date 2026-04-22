package org.apache.pdfbox.pdmodel.common.filespecification;

import org.apache.pdfbox.pdmodel.common.filespecification.PDEmbeddedFile;
import org.apache.pdfbox.pdmodel.common.filespecification.PDComplexFileSpecification;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDComplexFileSpecification_setEmbeddedFileUnicode_Test {

    private PDComplexFileSpecification fileSpecification;

    @BeforeEach
    public void setUp() {
        fileSpecification = new PDComplexFileSpecification();
    }

    @Test
    public void testSetEmbeddedFileUnicode_WithNonNullFile_ShouldSetFileInEFDictionary() {
        // Arrange
        // Create a PDEmbeddedFile using a valid constructor
        PDEmbeddedFile embeddedFile = new PDEmbeddedFile(fileSpecification.getCOSObject(), null, COSName.getPDFName("TestFile.pdf"));
        
        // Act
        fileSpecification.setEmbeddedFileUnicode(embeddedFile);
        
        // Assert
        COSDictionary efDictionary = (COSDictionary) fileSpecification.getCOSObject().getDictionary(COSName.EF);
        assertNotNull(efDictionary, "EF dictionary should not be null after setting embedded file.");
        assertEquals(embeddedFile.getCOSObject(), efDictionary.getItem(COSName.UF), "The embedded file should be set in the EF dictionary.");
    }

    @Test
    public void testSetEmbeddedFileUnicode_WithNullFile_ShouldNotModifyEFDictionary() {
        // Arrange
        PDEmbeddedFile embeddedFile = new PDEmbeddedFile(fileSpecification.getCOSObject(), null, COSName.getPDFName("TestFile.pdf"));
        fileSpecification.setEmbeddedFileUnicode(embeddedFile); // Set it first
        
        // Act
        fileSpecification.setEmbeddedFileUnicode(null);
        
        // Assert
        COSDictionary efDictionary = (COSDictionary) fileSpecification.getCOSObject().getDictionary(COSName.EF);
        assertNotNull(efDictionary, "EF dictionary should still not be null.");
        assertEquals(embeddedFile.getCOSObject(), efDictionary.getItem(COSName.UF), "The embedded file should remain unchanged in the EF dictionary.");
    }
}