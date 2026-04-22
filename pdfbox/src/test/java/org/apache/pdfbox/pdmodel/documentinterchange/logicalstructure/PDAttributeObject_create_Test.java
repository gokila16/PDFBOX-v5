package org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDExportFormatAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDLayoutAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDListAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDPrintFieldAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDTableAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDUserAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDDefaultAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDAttributeObject; // This import is needed because PDAttributeObject is in logicalstructure, but the test is for its create method which returns taggedpdf objects.

public class PDAttributeObject_create_Test {

    @Test
    void createReturnsDefaultAttributeObjectWhenOwnerIsNull() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary();
        COSDictionary dictionary = new COSDictionary();
        // Method calls: PDAttributeObject.create(dictionary)
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        // Assertions: assertInstanceOf(PDDefaultAttributeObject.class, result)
        assertInstanceOf(PDDefaultAttributeObject.class, result);
    }

    @Test
    void createReturnsUserAttributeObjectWhenOwnerIsUserProperties() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); dictionary.setName(COSName.O, "UserProperties");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, "UserProperties");
        // Method calls: PDAttributeObject.create(dictionary)
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        // Assertions: assertInstanceOf(PDUserAttributeObject.class, result)
        assertInstanceOf(PDUserAttributeObject.class, result);
    }

    @Test
    void createReturnsListAttributeObjectWhenOwnerIsList() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); dictionary.setName(COSName.O, "List");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, "List");
        // Method calls: PDAttributeObject.create(dictionary)
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        // Assertions: assertInstanceOf(PDListAttributeObject.class, result)
        assertInstanceOf(PDListAttributeObject.class, result);
    }

    @Test
    void createReturnsPrintFieldAttributeObjectWhenOwnerIsPrintField() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); dictionary.setName(COSName.O, "PrintField");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, "PrintField");
        // Method calls: PDAttributeObject.create(dictionary)
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        // Assertions: assertInstanceOf(PDPrintFieldAttributeObject.class, result)
        assertInstanceOf(PDPrintFieldAttributeObject.class, result);
    }

    @Test
    void createReturnsTableAttributeObjectWhenOwnerIsTable() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); dictionary.setName(COSName.O, "Table");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, "Table");
        // Method calls: PDAttributeObject.create(dictionary)
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        // Assertions: assertInstanceOf(PDTableAttributeObject.class, result)
        assertInstanceOf(PDTableAttributeObject.class, result);
    }

    @Test
    void createReturnsLayoutAttributeObjectWhenOwnerIsLayout() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); dictionary.setName(COSName.O, "Layout");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, "Layout");
        // Method calls: PDAttributeObject.create(dictionary)
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        // Assertions: assertInstanceOf(PDLayoutAttributeObject.class, result)
        assertInstanceOf(PDLayoutAttributeObject.class, result);
    }

    @Test
    void createReturnsExportFormatAttributeObjectWhenOwnerIsXML100() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); dictionary.setName(COSName.O, "XML-1.00");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, "XML-1.00");
        // Method calls: PDAttributeObject.create(dictionary)
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        // Assertions: assertInstanceOf(PDExportFormatAttributeObject.class, result)
        assertInstanceOf(PDExportFormatAttributeObject.class, result);
    }

    @Test
    void createReturnsExportFormatAttributeObjectWhenOwnerIsHTML320() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); dictionary.setName(COSName.O, "HTML-3.20");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, "HTML-3.20");
        // Method calls: PDAttributeObject.create(dictionary)
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        // Assertions: assertInstanceOf(PDExportFormatAttributeObject.class, result)
        assertInstanceOf(PDExportFormatAttributeObject.class, result);
    }

    @Test
    void createReturnsExportFormatAttributeObjectWhenOwnerIsHTML401() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); dictionary.setName(COSName.O, "HTML-4.01");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, "HTML-4.01");
        // Method calls: PDAttributeObject.create(dictionary)
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        // Assertions: assertInstanceOf(PDExportFormatAttributeObject.class, result)
        assertInstanceOf(PDExportFormatAttributeObject.class, result);
    }

    @Test
    void createReturnsExportFormatAttributeObjectWhenOwnerIsOEB100() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); dictionary.setName(COSName.O, "OEB-1.00");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, "OEB-1.00");
        // Method calls: PDAttributeObject.create(dictionary)
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        // Assertions: assertInstanceOf(PDExportFormatAttributeObject.class, result)
        assertInstanceOf(PDExportFormatAttributeObject.class, result);
    }

    @Test
    void createReturnsExportFormatAttributeObjectWhenOwnerIsRTF105() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); dictionary.setName(COSName.O, "RTF-1.05");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, "RTF-1.05");
        // Method calls: PDAttributeObject.create(dictionary)
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        // Assertions: assertInstanceOf(PDExportFormatAttributeObject.class, result)
        assertInstanceOf(PDExportFormatAttributeObject.class, result);
    }

    @Test
    void createReturnsExportFormatAttributeObjectWhenOwnerIsCSS100() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); dictionary.setName(COSName.O, "CSS-1.00");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, "CSS-1.00");
        // Method calls: PDAttributeObject.create(dictionary)
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        // Assertions: assertInstanceOf(PDExportFormatAttributeObject.class, result)
        assertInstanceOf(PDExportFormatAttributeObject.class, result);
    }

    @Test
    void createReturnsExportFormatAttributeObjectWhenOwnerIsCSS200() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); dictionary.setName(COSName.O, "CSS-2.00");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, "CSS-2.00");
        // Method calls: PDAttributeObject.create(dictionary)
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        // Assertions: assertInstanceOf(PDExportFormatAttributeObject.class, result)
        assertInstanceOf(PDExportFormatAttributeObject.class, result);
    }

    @Test
    void createReturnsDefaultAttributeObjectWhenOwnerIsUnrecognized() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); dictionary.setName(COSName.O, "UnknownOwnerType");
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, "UnknownOwnerType");
        // Method calls: PDAttributeObject.create(dictionary)
        PDAttributeObject result = PDAttributeObject.create(dictionary);
        // Assertions: assertInstanceOf(PDDefaultAttributeObject.class, result)
        assertInstanceOf(PDDefaultAttributeObject.class, result);
    }
}