package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.form.PDTerminalField;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDAnnotationWidget_setParent_Test {

    @Test
    public void setParentValidField() throws Exception {
        PDDocument _doc_field = new PDDocument();
        PDAcroForm _form_field = new PDAcroForm(_doc_field);
        PDTerminalField field = new PDTextField(_form_field);
        PDAnnotationWidget instance = new PDAnnotationWidget();
        instance.setParent(field);
        // No assertion needed as we are verifying no exception is thrown.
    }

    @Test
    public void setParentSameDictionaryField() throws Exception {
        PDDocument _doc_field = new PDDocument();
        PDAcroForm _form_field = new PDAcroForm(_doc_field);
        PDTerminalField field = new PDTextField(_form_field);
        PDAnnotationWidget instance = new PDAnnotationWidget();
        // Assuming instance and field share the same dictionary
        assertThrows(IllegalArgumentException.class, () -> instance.setParent(field));
        // Check that the exception message is as expected (if needed).
    }

    @Test
    public void setParentNullField() throws Exception {
        PDAnnotationWidget instance = new PDAnnotationWidget();
        assertThrows(NullPointerException.class, () -> instance.setParent(null));
        // Check that the exception is indeed a NullPointerException.
    }
}