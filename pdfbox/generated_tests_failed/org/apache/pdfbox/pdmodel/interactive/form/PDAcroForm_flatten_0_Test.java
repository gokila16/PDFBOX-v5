package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

// Class name corrected as per strict constraint
public class PDAcroForm_flatten_0_Test
{
    @Test
    public void flatten_dynamicXfaForm_returnsEarly() throws IOException, URISyntaxException
    {
        File pdfFile = new File(getClass().getClassLoader().getResource("dynamic_xfa_form.pdf").toURI());
        // Corrected PDDocument.load() to use File directly
        try (PDDocument document = PDDocument.load(pdfFile)) {
            PDAcroForm acroForm = document.getDocumentCatalog().getAcroForm();
            List<PDField> initialFields = acroForm.getFields();
            assertFalse(initialFields.isEmpty(), "Precondition: Document must have fields for this test");
            // Assume dynamic_xfa_form.pdf is configured such that acroForm.xfaIsDynamic() returns true

            assertDoesNotThrow(() -> acroForm.flatten());
            List<PDField> fieldsAfterFlatten = acroForm.getFields();
            assertNotNull(fieldsAfterFlatten);
            assertFalse(fieldsAfterFlatten.isEmpty(), "Fields should not be flattened for dynamic XFA forms");
        }
    }

    @Test
    public void flatten_noFormFields_doesNothing() throws IOException, URISyntaxException
    {
        File pdfFile = new File(getClass().getClassLoader().getResource("no_form_fields.pdf").toURI());
        // Corrected PDDocument.load() to use File directly
        try (PDDocument document = PDDocument.load(pdfFile)) {
            PDAcroForm acroForm = document.getDocumentCatalog().getAcroForm();
            assertTrue(acroForm.getFields().isEmpty(), "Precondition: Document must have no fields for this test");
            // Assume no_form_fields.pdf is configured such that acroForm.xfaIsDynamic() returns false

            assertDoesNotThrow(() -> acroForm.flatten());
            List<PDField> fieldsAfterFlatten = acroForm.getFields();
            assertNotNull(fieldsAfterFlatten);
            assertTrue(fieldsAfterFlatten.isEmpty(), "No fields should be present after flattening an empty form");
        }
    }

    @Test
    public void flatten_withFormFields_removesFields() throws IOException, URISyntaxException
    {
        File pdfFile = new File(getClass().getClassLoader().getResource("form_with_fields.pdf").toURI());
        // Corrected PDDocument.load() to use File directly
        try (PDDocument document = PDDocument.load(pdfFile)) {
            PDAcroForm acroForm = document.getDocumentCatalog().getAcroForm();
            List<PDField> initialFields = acroForm.getFields();
            assertFalse(initialFields.isEmpty(), "Precondition: Document must have fields for this test");
            // Assume form_with_fields.pdf is configured such that acroForm.xfaIsDynamic() returns false

            assertDoesNotThrow(() -> acroForm.flatten());
            List<PDField> fieldsAfterFlatten = acroForm.getFields();
            assertNotNull(fieldsAfterFlatten);
            assertTrue(fieldsAfterFlatten.isEmpty(), "All fields should be removed after flattening");
        }
    }
}