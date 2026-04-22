package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDVariableText;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;

public class PDVariableText_setRichTextValue_Test {

    @Test
    public void setRichTextValueWithNonNullString() throws Exception {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        String richTextValue = "test";

        // Method calls
        instance.setRichTextValue(richTextValue);
        COSBase cosObjectContainer = instance.getCOSObject();
        COSBase cosBase = cosObjectContainer.getItem(COSName.RV);

        // Assertions
        Assertions.assertNotNull(cosBase);
        Assertions.assertTrue(cosBase instanceof COSString);
        COSString cosString = (COSString) cosBase;
        Assertions.assertEquals("test", cosString.getString());
    }

    @Test
    public void setRichTextValueWithNullString() throws Exception {
        // Setup
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        instance.getCOSObject().setItem(COSName.RV, new COSString("initial"));
        String richTextValue = null;

        // Method calls
        instance.setRichTextValue(richTextValue);
        COSBase cosObjectContainer = instance.getCOSObject();
        COSBase cosBase = cosObjectContainer.getItem(COSName.RV);

        // Assertions
        Assertions.assertNull(cosBase);
    }
}