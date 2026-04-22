package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.apache.pdfbox.pdmodel.interactive.form.PDVariableText;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVariableText_getQ_Test {

    @Test
    public void getQReturnsDefaultValueWhenNoInheritableAttribute() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        int result = instance.getQ();
        Assertions.assertEquals(0, result);
    }

    @Test
    public void getQReturnsInheritableAttributeValue() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        COSNumber cosNumber = COSNumber.get("1"); // Assuming this is a valid call
        instance.getCOSObject().setItem(COSName.Q, cosNumber);
        int result = instance.getQ();
        Assertions.assertEquals(1, result);
    }

    @Test
    public void getQReturnsInheritableAttributeValueWhenNull() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        // No inheritable attribute set
        int result = instance.getQ();
        Assertions.assertEquals(0, result);
    }
}