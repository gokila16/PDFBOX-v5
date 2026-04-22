package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField; // Added this import to instantiate a concrete PDField
import java.lang.IllegalArgumentException;

public class PDField_setPartialName_Test {

    @Test
    public void setPartialNameSuccessfully() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);
        // PDField is abstract; cannot be instantiated. Use a concrete subclass like PDTextField.
        PDField field = new PDTextField(acroForm);
        String validName = "TestFieldName";

        // Method calls:
        field.setPartialName(validName);
        COSDictionary cosDictionary = field.getCOSObject();
        String retrievedName = cosDictionary.getString(COSName.T);

        // Assertions:
        Assertions.assertEquals(validName, retrievedName);
    }

    @Test
    public void setPartialNameThrowsExceptionForPeriod() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);
        // PDField is abstract; cannot be instantiated. Use a concrete subclass like PDTextField.
        PDField field = new PDTextField(acroForm);
        String invalidName = "Invalid.Name";

        // Method calls:
        Assertions.assertThrows(IllegalArgumentException.class, () -> field.setPartialName(invalidName));
        // Assertions:
        // The assertThrows call itself verifies the exception and its type.
    }
}