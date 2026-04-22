package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.apache.pdfbox.pdmodel.interactive.form.PDVariableText;

public class PDVariableText_setRichTextValue_Test {

    @Test
    public void setRichTextValueWithNonNullString() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        String richTextValue = "test";

        // Method calls:
        instance.setRichTextValue(richTextValue);
        COSDictionary cosObject = instance.getCOSObject();
        COSBase item = cosObject.getItem(COSName.RV);

        // Assertions:
        assertNotNull(item);
        assertTrue(item instanceof COSString);
        COSString cosString = (COSString) item;
        assertEquals("test", cosString.getString());
    }

    @Test
    public void setRichTextValueWithNullString() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        String initialRichTextValue = "initialValue";
        instance.setRichTextValue(initialRichTextValue); // Pre-set a value to ensure removal is tested
        String richTextValue = null;

        // Method calls:
        instance.setRichTextValue(richTextValue);
        COSDictionary cosObject = instance.getCOSObject();
        COSBase item = cosObject.getItem(COSName.RV);

        // Assertions:
        assertNull(item);
    }
}