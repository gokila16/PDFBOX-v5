package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDTerminalField;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;

public class PDTerminalField_getFieldType_Test
{
    @Test
    public void testFieldTypeFromCOSObject() throws Exception
    {
        // Setup:
        // The PDDocument needs to be closed to prevent resource leaks.
        // Using try-with-resources ensures it's closed automatically.
        try (PDDocument _doc_instance = new PDDocument()) {
            PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
            PDTerminalField instance = new PDTextField(_form_instance);
            COSDictionary cosObject = instance.getCOSObject();
            String expectedFieldType = "Tx";
            cosObject.setName(COSName.FT, expectedFieldType);

            // Method calls:
            String actualFieldType = instance.getFieldType();

            // Assertions:
            Assertions.assertEquals(expectedFieldType, actualFieldType);
        }
    }

    @Test
    public void testFieldTypeFromParent() throws Exception
    {
        // Setup:
        // The PDDocument needs to be closed to prevent resource leaks.
        // Using try-with-resources ensures it's closed automatically.
        try (PDDocument _doc_instance = new PDDocument()) {
            PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
            PDTerminalField instance = new PDTextField(_form_instance);
            PDTerminalField parentField = new PDTextField(_form_instance);
            instance.setParent(parentField);
            COSDictionary parentCosObject = parentField.getCOSObject();
            String expectedFieldType = "Btn";
            parentCosObject.setName(COSName.FT, expectedFieldType);
            // Ensure child's COSObject does not have FT set, so it will be null
            // (default for new PDTextField)

            // Method calls:
            String actualFieldType = instance.getFieldType();

            // Assertions:
            Assertions.assertEquals(expectedFieldType, actualFieldType);
        }
    }

    @Test
    public void testFieldTypeNullAndNoParent() throws Exception
    {
        // Setup:
        // The PDDocument needs to be closed to prevent resource leaks.
        // Using try-with-resources ensures it's closed automatically.
        
try (PDDocument _doc_instance = new PDDocument()) {
            PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
            PDTerminalField instance = new PDTextField(_form_instance);
            // Ensure child's COSObject does not have FT set (default for new PDTextField)
            // Ensure no parent is set (default for new PDTextField)

            // Method calls:
            String actualFieldType = instance.getFieldType();

            // Assertions:
            Assertions.assertNull(actualFieldType);
        }
    }
}