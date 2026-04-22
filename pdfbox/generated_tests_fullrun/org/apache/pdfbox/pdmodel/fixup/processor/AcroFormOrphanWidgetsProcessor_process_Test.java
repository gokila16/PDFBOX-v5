package org.apache.pdfbox.pdmodel.fixup.processor;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;

public class AcroFormOrphanWidgetsProcessor_process_Test {

    // Test method 1: processWithExistingAcroForm
    @Test
    void processWithExistingAcroForm() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        COSDictionary acroFormDictionary = new COSDictionary();
        PDAcroForm acroForm = new PDAcroForm(document);
        PDDocumentCatalog catalog = document.getDocumentCatalog(); // Adhering to rule 8: no chained calls
        catalog.setAcroForm(acroForm);
        AcroFormOrphanWidgetsProcessor instance = new AcroFormOrphanWidgetsProcessor(document);

        // Method calls & Assertions:
        assertDoesNotThrow(() -> instance.process());

        // Clean up
        document.close();
    }

    // Test method 2: processWithNullAcroForm
    @Test
    void processWithNullAcroForm() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        // No AcroForm is set on the document catalog, so getAcroForm() will return null.
        AcroFormOrphanWidgetsProcessor instance = new AcroFormOrphanWidgetsProcessor(document);

        // Method calls & Assertions:
        assertDoesNotThrow(() -> instance.process());

        // Clean up
        document.close();
    }
}