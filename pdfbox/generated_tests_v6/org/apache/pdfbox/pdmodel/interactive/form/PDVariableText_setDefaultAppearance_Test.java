package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.apache.pdfbox.pdmodel.interactive.form.PDVariableText;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVariableText_setDefaultAppearance_Test {

    @Test
    public void setDefaultAppearance_validInput() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        String daValue = "test";
        instance.setDefaultAppearance(daValue);
        Assertions.assertEquals(daValue, instance.getCOSObject().getString(COSName.DA));
    }

    @Test
    public void setDefaultAppearance_nullInput() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        String daValue = "test";
        instance.setDefaultAppearance(daValue);
        instance.setDefaultAppearance(null);
        Assertions.assertNull(instance.getCOSObject().getString(COSName.DA));
    }

    @Test
    public void setDefaultAppearance_emptyString() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        String daValue = "test";
        instance.setDefaultAppearance(daValue);
        instance.setDefaultAppearance("");
        Assertions.assertEquals("", instance.getCOSObject().getString(COSName.DA));
    }
}