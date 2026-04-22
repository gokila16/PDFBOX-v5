package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Test; // Changed from org.junit.jupiter.api.*;
import org.apache.pdfbox.pdmodel.interactive.form.PDTerminalField;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.PDDocument;

import static org.junit.jupiter.api.Assertions.*;

public class PDAnnotationWidget_setParent_Test {

    @Test
    public void setParentSetsParentFieldWhenDictionariesAreDifferent() throws Exception {
        // Setup:
        org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget instance = new org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget();
        org.apache.pdfbox.pdmodel.PDDocument _doc_field = new org.apache.pdfbox.pdmodel.PDDocument();
        org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm _form_field = new org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm(_doc_field);
        org.apache.pdfbox.pdmodel.interactive.form.PDTerminalField field = new org.apache.pdfbox.pdmodel.interactive.form.PDTextField(_form_field);
        // The default construction of PDAnnotationWidget and PDTextField ensures they have distinct underlying COSDictionary objects.

        // Method calls:
        instance.setParent(field);

        // Assertions:
        // Assumption: For the receiver (PDAnnotationWidget), public methods including inherited ones like getParent() are callable.
        org.apache.pdfbox.pdmodel.interactive.form.PDTerminalField actualParent = instance.getParent();
        assertSame(field, actualParent);
    }
}