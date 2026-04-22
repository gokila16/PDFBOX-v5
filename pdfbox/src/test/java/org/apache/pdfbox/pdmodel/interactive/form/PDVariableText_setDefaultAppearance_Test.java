package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;

public class PDVariableText_setDefaultAppearance_Test
{
    @Test
    public void setDefaultAppearance_noKidsKey_setsMainDA() throws Exception
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        instance.getCOSObject().removeItem(COSName.KIDS); // Ensure no KIDS key is present initially

        // Method calls:
        String daValue = "test";
        instance.setDefaultAppearance(daValue);

        // Assertions:
        Assertions.assertEquals("test", instance.getCOSObject().getString(COSName.DA));
        Assertions.assertFalse(instance.getCOSObject().containsKey(COSName.KIDS));
    }

    @Test
    public void setDefaultAppearance_kidsKeyPresentButEmptyWidgets_setsMainDA() throws Exception
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        // Simulate KIDS key presence that results in empty widgets list
        // getCOSArray(COSName.KIDS) will return null if the object is not a COSArray,
        // leading to getWidgets() returning an empty list.
        instance.getCOSObject().setItem(COSName.KIDS, new COSDictionary());

        // Method calls:
        String daValue = "test";
        instance.setDefaultAppearance(daValue);

        // Assertions:
        Assertions.assertEquals("test", instance.getCOSObject().getString(COSName.DA));
        Assertions.assertTrue(instance.getCOSObject().containsKey(COSName.KIDS));
        Assertions.assertTrue(instance.getCOSObject().getCOSObject(COSName.KIDS) instanceof COSDictionary);
        Assertions.assertNull(instance.getCOSObject().getCOSArray(COSName.KIDS)); // Confirm getCOSArray returns null
    }

    @Test
    public void setDefaultAppearance_nullValue_removesMainDA() throws Exception
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm
(_doc_instance);
        PDVariableText instance = new PDTextField(_form_instance);
        instance.getCOSObject().setString(COSName.DA, "initial DA");
        instance.getCOSObject().removeItem(COSName.KIDS); // Ensure no KIDS key

        // Method calls:
        instance.setDefaultAppearance((String) null);

        // Assertions:
        Assertions.assertFalse(instance.getCOSObject().containsKey(COSName.DA));
        Assertions.assertFalse(instance.getCOSObject().containsKey(COSName.KIDS));
    }
}