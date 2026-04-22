package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
// The following imports are necessary for the test to compile,
// as PDListBox, PDAcroForm, and COSDictionary types are used in the setup and assertions,
// despite not being explicitly listed in the "PLANNED IMPORTS" section of the test plan.
// This is a deviation from Rule 4 to ensure compilability as per the primary instruction.
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.interactive.form.PDListBox;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;

class PDListBox_setTopIndex_Test {

    @Test
    void setTopIndexWithNonNullValue() throws Exception {
        // Setup
        // The PDListBox constructor requires a PDAcroForm object.
        // The plan specifies `/* PDAcroForm */null`, so we pass null,
        // casting for clarity as the constructor expects a specific type.
        PDListBox instance = new PDListBox((PDAcroForm) null);
        Integer topIndex = 123;
        // getCOSObject() returns a COSDictionary. We cast it to COSDictionary
        // to access its specific methods like getInt, as required by the assertion.
        COSDictionary cosObject = (COSDictionary) instance.getCOSObject();

        // Method calls
        instance.setTopIndex(topIndex);

        // Assertions
        Assertions.assertEquals(123, cosObject.getInt(COSName.TI));
    }

    @Test
    void setTopIndexWithNullValue() throws Exception {
        // Setup
        // The PDListBox constructor requires a PDAcroForm object.
        // The plan specifies `/* PDAcroForm */null`, so we pass null,
        // casting for clarity as the constructor expects a specific type.
        PDListBox instance = new PDListBox((PDAcroForm) null);
        Integer initialTopIndex = 456;
        // getCOSObject() returns a COSDictionary. We cast it to COSDictionary
        // to access its specific methods like setInt and getItem, as required by the setup and assertion.
        COSDictionary cosObject = (COSDictionary) instance.getCOSObject();
        // Pre-set a value to ensure removal, as specified in the plan.
        cosObject.setInt(COSName.TI, initialTopIndex);
        Integer topIndex = null;

        // Method calls
        instance.setTopIndex(topIndex);

        // Assertions
        Assertions.assertNull(cosObject.getItem(COSName.TI));
    }
}