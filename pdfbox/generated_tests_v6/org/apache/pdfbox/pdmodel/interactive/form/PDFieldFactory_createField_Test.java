package org.apache.pdfbox.pdmodel.interactive.form;

import java.util.HashSet;
import java.util.Set;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.apache.pdfbox.pdmodel.interactive.form.PDNonTerminalField;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDFieldFactory_createField_Test {

    @Test
    public void createFieldWithNonTerminalField() throws URISyntaxException {
        PDAcroForm form = new PDAcroForm((PDDocument) null);
        COSDictionary field = new COSDictionary();
        COSArray kids = new COSArray();
        COSDictionary kidField = new COSDictionary();
        kidField.setString(COSName.T, "FieldName");
        kids.add(kidField);
        field.setItem(COSName.KIDS, kids);
        PDNonTerminalField parent = new PDNonTerminalField(form);
        PDField result = PDFieldFactory.createField(form, field, parent);
        Assertions.assertTrue(result instanceof PDNonTerminalField);
    }

    @Test
    public void createFieldWithTextField() throws URISyntaxException {
        PDAcroForm form = new PDAcroForm((PDDocument) null);
        COSDictionary field = new COSDictionary();
        field.setString(COSName.T, "TextField");
        field.setString(COSName.FT, "Tx"); // Field type set to text
        PDNonTerminalField parent = new PDNonTerminalField(form);
        PDField result = PDFieldFactory.createField(form, field, parent);
        Assertions.assertTrue(result instanceof PDTextField);
    }

    @Test
    public void createFieldWithNullField() throws URISyntaxException {
        PDAcroForm form = new PDAcroForm((PDDocument) null);
        COSDictionary field = new COSDictionary();
        PDNonTerminalField parent = new PDNonTerminalField(form);
        PDField result = PDFieldFactory.createField(form, field, parent);
        Assertions.assertNull(result);
    }
}