package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;

public class PDTerminalField_getFieldFlags_Test {

    @Test
    void testGetFieldFlagsDefault() throws Exception {
        try (PDDocument _doc_instance = new PDDocument()) {
            PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
            
            PDDocumentCatalog catalog = _doc_instance.getDocumentCatalog();
            catalog.setAcroForm(_form_instance);

            PDTerminalField instance = new PDTextField(_form_instance);

            int result = instance.getFieldFlags();
            assertEquals(0, result, "Default field flags should be 0 for a new field without parent or explicit flags.");
        }
    }
}