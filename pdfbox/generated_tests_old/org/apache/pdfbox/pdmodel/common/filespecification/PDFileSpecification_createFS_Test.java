package org.apache.pdfbox.pdmodel.common.filespecification;

import static org.junit.jupiter.api.Assertions.*;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.ICOSVisitor;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class PDFileSpecification_createFS_Test {

    @Test
    void testCreateFSWithCOSString() throws IOException {
        // Arrange
        COSString cosString = new COSString("example.pdf");
        
        // Act
        PDFileSpecification fileSpecification = PDFileSpecification.createFS(cosString);
        
        // Assert
        assertNotNull(fileSpecification);
        assertTrue(fileSpecification instanceof PDSimpleFileSpecification, 
                   "Expected a PDSimpleFileSpecification for COSString input");
    }

    @Test
    void testCreateFSWithCOSDictionary() throws IOException {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem("Type", new COSString("FileSpec"));
        
        // Act
        PDFileSpecification fileSpecification = PDFileSpecification.createFS(cosDictionary);
        
        // Assert
        assertNotNull(fileSpecification);
        assertTrue(fileSpecification instanceof PDComplexFileSpecification, 
                   "Expected a PDComplexFileSpecification for COSDictionary input");
    }

    @Test
    void testCreateFSWithNullInput() throws IOException {
        // Arrange
        COSBase nullBase = null;
        
        // Act
        PDFileSpecification fileSpecification = PDFileSpecification.createFS(nullBase);
        
        // Assert
        assertNull(fileSpecification, "Expected null for null input");
    }

    @Test
    void testCreateFSWithInvalidInput() {
        // Arrange
        COSBase invalidBase = new COSBase() {
            @Override
            public void accept(ICOSVisitor visitor) {
                // No implementation needed for this test
            }
        }; // Anonymous class to simulate an unknown COSBase
        
        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            PDFileSpecification.createFS(invalidBase);
        });
        assertEquals("Error: Unknown file specification " + invalidBase, exception.getMessage());
    }
}