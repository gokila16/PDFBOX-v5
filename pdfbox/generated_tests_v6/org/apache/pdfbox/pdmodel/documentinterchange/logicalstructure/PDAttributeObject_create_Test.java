package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDExportFormatAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDLayoutAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDListAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDPrintFieldAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDTableAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDDefaultAttributeObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAttributeObject_create_Test {

    @Test
    public void testCreatePDUserAttributeObject() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, PDUserAttributeObject.OWNER_USER_PROPERTIES);
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        Assertions.assertTrue(result instanceof PDUserAttributeObject);
    }

    @Test
    public void testCreatePDExportFormatAttributeObject() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, PDExportFormatAttributeObject.OWNER_HTML_4_01);
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        Assertions.assertTrue(result instanceof PDExportFormatAttributeObject);
    }

    @Test
    public void testCreatePDDefaultAttributeObject() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, "unknown_owner");
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        Assertions.assertTrue(result instanceof PDDefaultAttributeObject);
    }
}