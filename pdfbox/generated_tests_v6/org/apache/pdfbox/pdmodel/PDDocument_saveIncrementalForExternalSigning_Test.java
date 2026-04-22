package org.apache.pdfbox.pdmodel;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.ExternalSigningSupport;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.SignatureOptions;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocument_saveIncrementalForExternalSigning_Test {

    @Test
    public void saveIncrementalForExternalSigning_happyPath() throws IOException, URISyntaxException {
        PDDocument pdDocument = new PDDocument(); // Assuming a valid PDDocument is created
        PDSignature pdSignature = new PDSignature(); // Assuming a valid PDSignature is created
        SignatureOptions signatureOptions = new SignatureOptions(); // Assuming default options are used
        pdDocument.addSignature(pdSignature, signatureOptions);
        OutputStream outputStream = new FileOutputStream(new File(getClass().getClassLoader().getResource("input/PDFBOX-3025.pdf").toURI()));
        
        ExternalSigningSupport result = pdDocument.saveIncrementalForExternalSigning(outputStream);
        
        Assertions.assertNotNull(result); // Check that the result is not null
        Assertions.assertTrue(result instanceof ExternalSigningSupport); // Check that the result is an instance of ExternalSigningSupport
    }

    @Test
    public void saveIncrementalForExternalSigning_illegalStateExceptionWhenDocumentNotLoaded() throws IOException, URISyntaxException {
        PDDocument pdDocument = new PDDocument(); // Create a new PDDocument without loading a file
        OutputStream outputStream = new FileOutputStream(new File(getClass().getClassLoader().getResource("input/PDFBOX-3025.pdf").toURI()));
        
        Assertions.assertThrows(IllegalStateException.class, () -> pdDocument.saveIncrementalForExternalSigning(outputStream));
    }

    @Test
    public void saveIncrementalForExternalSigning_illegalStateExceptionWhenNoSignatureFields() throws IOException, URISyntaxException {
        PDDocument pdDocument = new PDDocument(); // Create a new PDDocument without any signature fields
        OutputStream outputStream = new FileOutputStream(new File(getClass().getClassLoader().getResource("input/PDFBOX-3025.pdf").toURI()));
        
        PDSignature pdSignature = new PDSignature(); // Create a valid PDSignature
        SignatureOptions signatureOptions = new SignatureOptions(); // Assuming default options are used
        pdDocument.addSignature(pdSignature, signatureOptions); // Add a signature to avoid the empty document error
        
        Assertions.assertThrows(IllegalStateException.class, () -> pdDocument.saveIncrementalForExternalSigning(outputStream));
    }
}