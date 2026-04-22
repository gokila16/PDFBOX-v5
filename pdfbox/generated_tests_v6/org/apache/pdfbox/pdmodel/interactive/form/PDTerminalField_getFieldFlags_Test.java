package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDTerminalField;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDTerminalField_getFieldFlags_Test {

    @Test
    public void happyPathTest() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDTerminalField instance = new PDTextField(_form_instance);
        COSInteger ff = new COSInteger(5L); // Changed to long
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.FF, ff);
        instance.setCOSObject(dict);
        int retval = instance.getFieldFlags();
        Assertions.assertEquals(5, retval);
    }

    @Test
    public void parentFieldFlagsTest() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDTerminalField parentField = new PDTextField(_form_instance);
        COSInteger parentFF = new COSInteger(10L); // Changed to long
        COSDictionary parentDict = new COSDictionary();
        parentDict.setItem(COSName.FF, parentFF);
        parentField.setCOSObject(parentDict);
        PDTerminalField instance = new PDTextField(_form_instance);
        instance.setParent(parentField);
        int retval = instance.getFieldFlags();
        Assertions.assertEquals(10, retval);
    }

    @Test
    public void nullFieldFlagsTest() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDTerminalField instance = new PDTextField(_form_instance);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getFieldFlags());
    }
}