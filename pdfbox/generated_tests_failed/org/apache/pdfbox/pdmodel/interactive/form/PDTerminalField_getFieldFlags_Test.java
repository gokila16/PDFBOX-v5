package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.apache.pdfbox.pdmodel.interactive.form.PDTerminalField;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;

public class PDTerminalField_getFieldFlags_Test {

    @Test
    public void getFieldFlagsReturnsValueWhenFFPresent() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        COSDictionary dictionary = new COSDictionary();
        int expectedFlags = 123;
        COSInteger cosInteger = COSInteger.get(expectedFlags);
        dictionary.setItem(COSName.FF, cosInteger);
        PDTerminalField instance = new PDTextField(_form_instance, dictionary); // Corrected: Pass dictionary to constructor
        
        // Method calls:
        int result = instance.getFieldFlags();
        
        // Assertions:
        assertEquals(expectedFlags, result);
    }

    @Test
    public void getFieldFlagsReturnsParentFlagsWhenFFNotPresentAndParentExists() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        COSDictionary childDictionary = new COSDictionary(); // No FF in child
        PDTerminalField instance = new PDTextField(_form_instance, childDictionary); // Corrected: Pass dictionary to constructor
        
        COSDictionary parentDictionary = new COSDictionary();
        int expectedParentFlags = 456;
        COSInteger parentCosInteger = COSInteger.get(expectedParentFlags);
        parentDictionary.setItem(COSName.FF, parentCosInteger);
        PDTextField parentField = new PDTextField(_form_instance, parentDictionary); // Corrected: Pass dictionary to constructor
        
        // Corrected: Set parent relationship via COSObject, as setParent is protected
        instance.getCOSObject().setItem(COSName.P, parentField.getCOSObject()); 
        
        // Method calls:
        int result = instance.getFieldFlags();
        
        // Assertions:
        assertEquals(expectedParentFlags, result);
    }

    @Test
    public void getFieldFlagsReturnsZeroWhenFFNotPresentAndNoParent() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        COSDictionary dictionary = new COSDictionary(); // No FF in dictionary
        PDTerminalField instance = new PDTextField(_form_instance, dictionary); // Corrected: Pass dictionary to constructor
        // instance.getParent() will return null by default for a new field
        
        // Method calls:
        int result = instance.getFieldFlags();
        
        // Assertions:
        assertEquals(0, result);
    }
}