package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDAcroForm_flatten_1_Test {

    private PDDocument document;
    private PDAcroForm acroForm;

    @BeforeEach
    public void setUp() throws IOException {
        document = new PDDocument();
        PDPage page = new PDPage();
        document.addPage(page);
        acroForm = new PDAcroForm(document);
    }

    @Test
    public void testFlatten_WithNoFields_ShouldNotThrowException() throws IOException {
        // Attempt to flatten with no fields
        List<PDField> emptyFieldList = new ArrayList<>();
        acroForm.flatten(emptyFieldList, false);
        
        // No exception should be thrown, and the method should complete successfully
    }

    @Test
    public void testFlatten_WithDummyField_ShouldFlattenFields() throws IOException {
        // Create a dummy field manually since PDFieldFactory.createTextField is not available
        PDField dummyField = new PDField(acroForm.getCOSObject(), "dummyField", acroForm);
        acroForm.getFields().add(dummyField);
        
        // Flatten the fields
        List<PDField> fieldsToFlatten = new ArrayList<>(acroForm.getFields());
        acroForm.flatten(fieldsToFlatten, true);
        
        // Verify that the field is no longer in the AcroForm
        assertEquals(0, acroForm.getFields().size(), "The field should be removed after flattening.");
    }
}