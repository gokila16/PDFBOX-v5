package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.apache.pdfbox.pdmodel.interactive.form.PDVariableText;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVariableText_setDefaultStyleString_Test {

    @Test
    public void setDefaultStyleString_validInput() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        instance.setDefaultStyleString("test");
        COSString cosString = (COSString) instance.getCOSObject().getItem(COSName.DS);
        Assertions.assertEquals("test", cosString.getString());
    }

    @Test
    public void setDefaultStyleString_nullInput() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        instance.setDefaultStyleString("test");
        instance.setDefaultStyleString(null);
        Assertions.assertNull(instance.getCOSObject().getItem(COSName.DS));
    }

    @Test
    public void setDefaultStyleString_emptyString() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        instance.setDefaultStyleString(""); 
        COSString cosString = (COSString) instance.getCOSObject().getItem(COSName.DS);
        Assertions.assertEquals("", cosString.getString());
    }
}