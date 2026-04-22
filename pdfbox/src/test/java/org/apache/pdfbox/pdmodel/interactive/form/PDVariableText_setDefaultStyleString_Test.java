package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.apache.pdfbox.pdmodel.interactive.form.PDVariableText;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVariableText_setDefaultStyleString_Test {

    @Test
    public void setDefaultStyleStringWithNonNullValue() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        String defaultStyleString = "test";

        // Method calls:
        instance.setDefaultStyleString(defaultStyleString);
        COSDictionary cosObject = instance.getCOSObject();
        COSBase item = cosObject.getItem(COSName.DS);
        COSString cosString = (COSString) item;
        String actualString = cosString.getString();

        // Assertions:
        Assertions.assertNotNull(item);
        Assertions.assertTrue(item instanceof COSString);
        Assertions.assertEquals("test", actualString);
        
        _doc_instance.close();
    }

    @Test
    public void setDefaultStyleStringWithNullValue() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        // First set a value to ensure it can be removed
        String initialStyleString = "initial";
        instance.setDefaultStyleString(initialStyleString);

        // Method calls:
        instance.setDefaultStyleString((String) null);
        COSDictionary cosObject = instance.getCOSObject();
        COSBase item = cosObject.getItem(COSName.DS);

        // Assertions:
        Assertions.assertNull(item);

        _doc_instance.close();
    }
}