package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVariableText_setRichTextValue_Test {

    @Test
    public void setRichTextValue_happyPath() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        instance.setRichTextValue("test");
        Assertions.assertEquals("test", ((COSString) instance.getCOSObject().getItem(COSName.RV)).getString());
    }

    @Test
    public void setRichTextValue_nullInput() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        instance.setRichTextValue((String) null);
        Assertions.assertNull(instance.getCOSObject().getItem(COSName.RV));
    }

    @Test
    public void setRichTextValue_emptyString() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        instance.setRichTextValue("");
        Assertions.assertEquals("", ((COSString) instance.getCOSObject().getItem(COSName.RV)).getString());
    }
}