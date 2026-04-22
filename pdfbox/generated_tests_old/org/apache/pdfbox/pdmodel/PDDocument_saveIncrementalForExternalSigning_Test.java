package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.interactive.digitalsignature.ExternalSigningSupport;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.SignatureOptions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.*;

class PDDocument_saveIncrementalForExternalSigning_Test {

    private PDDocument pdDocument;
    private OutputStream outputStream;
    private PDSignature pdSignature;

    @BeforeEach
    void setUp() throws IOException {
        // Initialize a PDDocument and a PDSignature for testing
        pdDocument = new PDDocument();
        // Add a page to the document to avoid "Cannot sign an empty document" error
        pdDocument.addPage(new PDPage());
        outputStream = new ByteArrayOutputStream();
        pdSignature = new PDSignature();
        
        // Set up the signature options if needed
        SignatureOptions signatureOptions = new SignatureOptions();
        
        // Add the signature to the document
        pdDocument.addSignature(pdSignature, signatureOptions);
    }

    @Test
    void testSaveIncrementalForExternalSigning() throws IOException {
        // Act: Call the method under test
        ExternalSigningSupport externalSigningSupport = pdDocument.saveIncrementalForExternalSigning(outputStream);
        
        // Assert: Verify that the ExternalSigningSupport is not null
        assertNotNull(externalSigningSupport, "The ExternalSigningSupport should not be null after saving for external signing.");
        
        // Assert: Verify that the output stream is not empty
        assertTrue(((ByteArrayOutputStream) outputStream).size() > 0, "The output stream should contain data after saving for external signing.");
    }

    @Test
    void testSaveIncrementalForExternalSigning_ThrowsException_WhenDocumentNotLoaded() {
        // Arrange: Create a new PDDocument without loading it from a file or stream
        PDDocument emptyDocument = new PDDocument();
        
        // Act & Assert: Verify that an IllegalStateException is thrown
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            emptyDocument.saveIncrementalForExternalSigning(outputStream);
        });
        assertEquals("document was not loaded from a file or a stream", exception.getMessage());
    }

    @Test
    void testSaveIncrementalForExternalSigning_ThrowsException_WhenNoSignatureFields() throws IOException {
        // Arrange: Create a new PDDocument without adding any signatures
        PDDocument emptySignatureDocument = new PDDocument();
        // Add a page to the document to avoid "Cannot sign an empty document" error
        emptySignatureDocument.addPage(new PDPage());
        
        // Act & Assert: Verify that an IllegalStateException is thrown
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            emptySignatureDocument.saveIncrementalForExternalSigning(outputStream);
        });
        assertEquals("document does not contain signature fields", exception.getMessage());
    }

    @AfterEach
    void tearDown() throws IOException {
        if (pdDocument != null) {
            pdDocument.close();
        }
        if (outputStream != null) {
            outputStream.close();
        }
    }
}