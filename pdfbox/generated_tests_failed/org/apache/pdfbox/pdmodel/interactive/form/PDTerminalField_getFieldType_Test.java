package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDTerminalField;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PDTerminalField_getFieldType_Test {

    private PDDocument _doc_instance;
    private PDAcroForm _form_instance;

    @BeforeEach
    void setUp() {
        _doc_instance = new PDDocument();
        _form_instance = new PDAcroForm(_doc_instance);
    }

    @AfterEach
    void tearDown() throws IOException {
        if (_doc_instance != null) {
            _doc_instance.close();
        }
    }

    @Test
    void fieldTypeFoundDirectlyInCOSObject() throws IOException {
        // Scenario: Verifies that `getFieldType()` returns the field type when it is directly present in the field's COSObject, skipping the parent check.
        // Covers branches: Branch 1 (not-taken path: `fieldType == null` is false)
        // Setup:
        PDTerminalField instance = new PDTextField(_form_instance);
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setString(COSName.FT, "Tx");
        // Method calls:
        String actualFieldType = instance.getFieldType();
        // Assertions:
        assertEquals("Tx", actualFieldType);
    }

    @Test
    void fieldTypeNotFoundAndNoParent() throws IOException {
        // Scenario: Verifies that `getFieldType()` returns null when the field type is not in its COSObject and the field has no parent.
        // Covers branches: Branch 1 (not-taken path: `fieldType == null` is true, `getParent() != null` is false)
        // Setup:
        PDTerminalField instance = new PDTextField(_form_instance);
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.removeItem(COSName.FT);
        instance.setParent((org.apache.pdfbox.pdmodel.interactive.form.PDNonTerminalField) null);
        // Method calls:
        String actualFieldType = instance.getFieldType();
        // Assertions:
        assertNull(actualFieldType);
    }

    @Test
    void fieldTypeNotFoundButParentHasIt() throws IOException {
        // Scenario: Verifies that `getFieldType()` recursively retrieves the field type from its parent when not found directly in the current field's COSObject.
        // Covers branches: Branch 1 (taken path: `fieldType == null` is true, `getParent() != null` is true)
        // Setup:
        PDTerminalField instance = new PDTextField(_form_instance);
        COSDictionary instanceCosObject = instance.getCOSObject();
        instanceCosObject.removeItem(COSName.FT);

        org.apache.pdfbox.pdmodel.interactive.form.PDNonTerminalField parentInstance = new org.apache.pdfbox.pdmodel.interactive.form.PDNonTerminalField(_form_instance);
        COSDictionary parentCosObject = parentInstance.getCOSObject();
        parentCosObject.setString(COSName.FT, "Btn");
        instance.setParent(parentInstance);
        // Method calls:
        String actualFieldType = instance.getFieldType();
        // Assertions:
        assertEquals("Btn", actualFieldType);
    }

    @Test
    void fieldTypeNotFoundAndParentAlsoDoesNotHaveIt() throws IOException {
        // Scenario: Verifies that `getFieldType()` returns null when neither the field nor its parent (or any ancestor) has the field type.
        // Covers branches: Branch 1 (taken path: `fieldType == null` is true, `getParent() != null` is true, and the recursive call eventually returns null)
        // Setup:
        PDTerminalField instance = new PDTextField(_form_instance);
        COSDictionary instanceCosObject = instance.getCOSObject();
        instanceCosObject.removeItem(COSName.FT);

        org.apache.pdfbox.pdmodel.interactive.form.PDNonTerminalField parentInstance = new org.apache.pdfbox.pdmodel.interactive.form.PDNonTerminalField(_form_instance);
        COSDictionary parentCosObject = parentInstance.getCOSObject();
        parentCosObject.removeItem(COSName.FT);
        parentInstance.setParent((org.apache.pdfbox.pdmodel.interactive.form.PDNonTerminalField) null);

        instance.setParent(parentInstance);
        // Method calls:
        String actualFieldType = instance.getFieldType();
        // Assertions:
        assertNull(actualFieldType);
    }
}