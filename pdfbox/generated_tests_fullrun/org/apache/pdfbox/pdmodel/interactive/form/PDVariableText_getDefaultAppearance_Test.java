package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.apache.pdfbox.pdmodel.interactive.form.PDVariableText;

public class PDVariableText_getDefaultAppearance_Test {

    @Test
    void getDefaultAppearanceReturnsNullWhenDANotPresent() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        // No 'DA' attribute is explicitly set, so getInheritableAttribute(COSName.DA) will return null.

        String result = instance.getDefaultAppearance();

        assertNull(result);
        _doc_instance.close();
    }

    @Test
    void getDefaultAppearanceReturnsNullWhenDAIsNotCOSString() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        COSDictionary fieldDictionary = instance.getCOSObject();
        // COSNumber is abstract and cannot be instantiated directly.
        // Using COSDictionary as a non-COSString COSBase type that is instantiable and already imported.
        COSDictionary nonStringValue = new COSDictionary();
        fieldDictionary.setItem(COSName.DA, nonStringValue);

        String result = instance.getDefaultAppearance();

        assertNull(result);
        _doc_instance.close();
    }

    @Test
    void getDefaultAppearanceReturnsStringWhenDAIsCOSString() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        COSDictionary fieldDictionary = instance.getCOSObject();
        String expectedAppearance = "/Helv 12 Tf 0 g";
        COSString daString = new COSString(expectedAppearance);
        fieldDictionary.setItem(COSName.DA, daString);

        String result = instance.getDefaultAppearance();

        assertEquals(expectedAppearance, result);
        _doc_instance.close();
    }
}