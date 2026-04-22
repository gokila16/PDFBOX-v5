package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.SignatureInterface;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.SignatureOptions;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PDDocument_addSignature_Test {

    @Test
    void testAddSignatureSuccessfully() {
        // Arrange
        try (PDDocument document = new PDDocument()) {
            PDSignature signature = new PDSignature();
            SignatureInterface signatureInterface = null; // Mock or implement as needed
            SignatureOptions options = new SignatureOptions();
            options.setPage(0); // Set to the first page
            options.setPreferredSignatureSize(1024); // Set a preferred size

            // Act
            document.addSignature(signature, signatureInterface, options);

            // Assert
            PDAcroForm acroForm = document.getDocumentCatalog().getAcroForm(null);
            assertNotNull(acroForm, "AcroForm should be created when adding a signature.");
            
            List<PDField> fields = acroForm.getFields();
            assertEquals(1, fields.size(), "There should be one signature field added to the AcroForm.");
            
            PDSignatureField addedSignatureField = (PDSignatureField) fields.get(0);
            assertEquals(signature, addedSignatureField.getValue(), "The added signature field should match the provided signature.");
        } catch (IOException e) {
            fail("IOException should not have been thrown: " + e.getMessage());
        }
    }

    @Test
    void testAddSignatureToEmptyDocumentThrowsException() {
        // Arrange
        try (PDDocument emptyDocument = new PDDocument()) {
            PDSignature signature = new PDSignature();
            SignatureInterface signatureInterface = null; // Mock or implement as needed
            SignatureOptions options = new SignatureOptions();

            // Act & Assert
            IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
                emptyDocument.addSignature(signature, signatureInterface, options);
            });
            assertEquals("Cannot sign an empty document", exception.getMessage());
        } catch (IOException e) {
            fail("IOException should not have been thrown: " + e.getMessage());
        }
    }

    @Test
    void testAddMultipleSignaturesThrowsException() {
        // Arrange
        try (PDDocument document = new PDDocument()) {
            PDSignature firstSignature = new PDSignature();
            PDSignature secondSignature = new PDSignature();
            SignatureInterface signatureInterface = null; // Mock or implement as needed
            SignatureOptions options = new SignatureOptions();
            options.setPage(0); // Set to the first page

            // Act
            document.addSignature(firstSignature, signatureInterface, options);

            // Assert
            IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
                document.addSignature(secondSignature, signatureInterface, options);
            });
            assertEquals("Only one signature may be added in a document", exception.getMessage());
        } catch (IOException e) {
            fail("IOException should not have been thrown: " + e.getMessage());
        }
    }
}