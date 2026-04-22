package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.apache.pdfbox.pdmodel.interactive.form.PDVariableText;

public class PDVariableText_getQ_Test {

    @Test
    void getQReturnsDefaultWhenNoQuaddingSet() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        // Method calls:
        int result = instance.getQ();
        // Assertions:
        Assertions.assertEquals(0, result);
    }

    @Test
    void getQReturnsZeroWhenQuaddingIsZero() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        COSNumber cosNumber = COSNumber.get("0");
        instance.getCOSObject().setItem(COSName.Q, cosNumber);
        // Method calls:
        int result = instance.getQ();
        // Assertions:
        Assertions.assertEquals(0, result);
    }

    @Test
    void getQReturnsOneWhenQuaddingIsOne() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        COSNumber cosNumber = COSNumber.get("1");
        instance.getCOSObject().setItem(COSName.Q, cosNumber);
        // Method calls:
        int result = instance.getQ();
        // Assertions:
        Assertions.assertEquals(1, result);
    }

    @Test
    void getQReturnsTwoWhenQuaddingIsTwo() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        COSNumber cosNumber = COSNumber.get("2");
        instance.getCOSObject().setItem(COSName.Q, cosNumber);
        // Method calls:
        int result = instance.getQ();
        // Assertions:
        Assertions.assertEquals(2, result);
    }
}