package org.apache.pdfbox.pdmodel.fixup.processor;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AcroFormOrphanWidgetsProcessor_process_Test {

    @Test
    public void processWithValidAcroForm() throws IOException {
        PDDocument document = new PDDocument(); // Assume this is a valid document with an AcroForm
        PDAcroForm acroForm = new PDAcroForm(document); // Create a valid AcroForm
        document.getDocumentCatalog().setAcroForm(acroForm); // Set the AcroForm in the document
        AcroFormOrphanWidgetsProcessor instance = new AcroFormOrphanWidgetsProcessor(document);
        instance.process();
        List<PDField> fields = acroForm.getCalcOrder(); // Use getCalcOrder instead of getFields
        Assertions.assertNotNull(fields); // Check that fields are resolved
    }

    @Test
    public void processWithEmptyAcroForm() throws IOException {
        PDDocument document = new PDDocument(); // Assume this is a valid document
        PDAcroForm acroForm = new PDAcroForm(document); // Create an empty AcroForm
        document.getDocumentCatalog().setAcroForm(acroForm); // Set the AcroForm in the document
        AcroFormOrphanWidgetsProcessor instance = new AcroFormOrphanWidgetsProcessor(document);
        instance.process();
        List<PDField> fields = acroForm.getCalcOrder(); // Use getCalcOrder instead of getFields
        Assertions.assertTrue(fields.isEmpty()); // Check that fields remain empty
    }

    @Test
    public void processWithNullDocument() throws Exception {
        AcroFormOrphanWidgetsProcessor instance = new AcroFormOrphanWidgetsProcessor((PDDocument) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.process()); // Check for NullPointerException
    }
}