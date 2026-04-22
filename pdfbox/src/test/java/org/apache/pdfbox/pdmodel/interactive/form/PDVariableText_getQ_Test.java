package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.apache.pdfbox.pdmodel.interactive.form.PDVariableText;

public class PDVariableText_getQ_Test {

    @Test
    void getQReturnsDefaultWhenNoQAttribute() throws Exception {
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
    void getQReturnsZeroWhenQAttributeIsZero() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        COSDictionary dictionary = instance.getCOSObject();
        COSNumber number = COSNumber.get("0");
        dictionary.setItem(COSName.Q, number);
        // Method calls:
        int result = instance.getQ();
        // Assertions:
        Assertions.assertEquals(0, result);
    }

    @Test
    void getQReturnsOneWhenQAttributeIsOne() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        COSDictionary dictionary = instance.getCOSObject();
        COSNumber number = COSNumber.get("1");
        dictionary.setItem(COSName.Q, number);
        // Method calls:
        int result = instance.getQ();
        // Assertions:
        Assertions.assertEquals(1, result);
    }

    @Test
    void getQReturnsTwoWhenQAttributeIsTwo() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        COSDictionary dictionary = instance.getCOSObject();
        COSNumber number = COSNumber.get("2");
        dictionary.setItem(COSName.Q, number);
        // Method calls:
        int result = instance.getQ();
        // Assertions:
        Assertions.assertEquals(2, result);
    }

    @Test
    void getQReturnsInvalidValueWhenQAttributeIsInvalid() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        COSDictionary dictionary = instance.getCOSObject();
        COSNumber number = COSNumber.get("3");
        dictionary.setItem(COSName.Q, number);
        // Method calls:
        int result = instance.getQ();
        // Assertions:
        Assertions.assertEquals(3, result);
    }
}