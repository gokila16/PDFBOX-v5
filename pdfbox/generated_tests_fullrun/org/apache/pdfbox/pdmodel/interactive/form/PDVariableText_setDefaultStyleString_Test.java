package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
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

public class PDVariableText_setDefaultStyleString_Test {

    @Test
    void setDefaultStyleString_withNonNullValue_setsStyle() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        String defaultStyleString = "test";

        // Method calls:
        instance.setDefaultStyleString(defaultStyleString);
        COSDictionary cosObject = instance.getCOSObject();
        COSBase item = cosObject.getItem(COSName.DS);

        // Assertions:
        assertNotNull(item);
        assertTrue(item instanceof COSString);
        COSString cosString = (COSString) item;
        assertEquals("test", cosString.getString());
    }

    @Test
    void setDefaultStyleString_withNullValue_removesStyle() throws Exception {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        String initialStyle = "initialStyle";
        instance.setDefaultStyleString(initialStyle); // Pre-set a value to ensure removal
        String defaultStyleString = null;

        // Method calls:
        instance.setDefaultStyleString(defaultStyleString);
        COSDictionary cosObject = instance.getCOSObject();
        COSBase item = cosObject.getItem(COSName.DS);

        // Assertions:
        assertNull(item);
    }
}