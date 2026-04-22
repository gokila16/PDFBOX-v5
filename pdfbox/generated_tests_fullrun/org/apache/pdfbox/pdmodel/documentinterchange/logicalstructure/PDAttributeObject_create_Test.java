package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
// The following imports were incorrect, PDDefaultAttributeObject and PDUserAttributeObject
// are in the same package as PDAttributeObject and this test class (logicalstructure).
// import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDDefaultAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDExportFormatAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDLayoutAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDListAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDPrintFieldAttributeObject;
import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDTableAttributeObject;
// import org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf.PDUserAttributeObject;

public class PDAttributeObject_create_Test {

    @Test
    void createWithNullOwner() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Method calls:
        // PDAttributeObject is in the same package as this test, so no FQN or import needed if not explicitly imported.
        // The previous code used the incorrect 'taggedpdf' package for PDAttributeObject.
        PDAttributeObject result = 
            PDAttributeObject.create(dictionary);
        // Assertions:
        assertInstanceOf(PDDefaultAttributeObject.class, result);
        assertSame(dictionary, result.getCOSObject());
    }

    @Test
    void createUserAttributeObject() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, PDUserAttributeObject.OWNER_USER_PROPERTIES);
        // Method calls:
        // PDAttributeObject is in the same package as this test, so no FQN or import needed if not explicitly imported.
        PDAttributeObject result = 
            PDAttributeObject.create(dictionary);
        // Assertions:
        assertInstanceOf(PDUserAttributeObject.class, result);
        assertSame(dictionary, result.getCOSObject());
    }

    @Test
    void createListAttributeObject() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, PDListAttributeObject.OWNER_LIST);
        // Method calls:
        // PDAttributeObject is in the same package as this test, so no FQN or import needed if not explicitly imported.
        PDAttributeObject result = 
            PDAttributeObject.create(dictionary);
        // Assertions:
        assertInstanceOf(PDListAttributeObject.class, result);
        assertSame(dictionary, result.getCOSObject());
    }

    @Test
    void createPrintFieldAttributeObject() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, PDPrintFieldAttributeObject.OWNER_PRINT_FIELD);
        // Method calls:
        // PDAttributeObject is in the same package as this test, so no FQN or import needed if not explicitly imported.
        PDAttributeObject result = 
            PDAttributeObject.create(dictionary);
        // Assertions:
        assertInstanceOf(PDPrintFieldAttributeObject.class, result);
        assertSame(dictionary, result.getCOSObject());
    }

    @Test
    void createTableAttributeObject() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, PDTableAttributeObject.OWNER_TABLE);
        // Method calls:
        // PDAttributeObject is in the same package as this test, so no FQN or import needed if not explicitly imported.
        PDAttributeObject result = 
            PDAttributeObject.create(dictionary);
        // Assertions:
        assertInstanceOf(PDTableAttributeObject.class, result);
        assertSame(dictionary, result.getCOSObject());
    }

    @Test
    void createLayoutAttributeObject() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, PDLayoutAttributeObject.OWNER_LAYOUT);
        // Method calls:
        // PDAttributeObject is in the same package as this test, so no FQN or import needed if not explicitly imported.
        PDAttributeObject result = 
            PDAttributeObject.create(dictionary);
        // Assertions:
        assertInstanceOf(PDLayoutAttributeObject.class, result);
        assertSame(dictionary, result.getCOSObject());
    }

    @Test
    void createExportFormatAttributeObjectXml100() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, PDExportFormatAttributeObject.OWNER_XML_1_00);
        // Method calls:
        // PDAttributeObject is in the same package as this test, so no FQN or import needed if not explicitly imported.
        PDAttributeObject result = 
            PDAttributeObject.create(dictionary);
        // Assertions:
        assertInstanceOf(PDExportFormatAttributeObject.class, result);
        assertSame(dictionary, result.getCOSObject());
    }

    @Test
    void createWithUnknownOwner() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setName(COSName.O, "UNKNOWN_OWNER_TYPE");
        // Method calls:
        // PDAttributeObject is in the same package as this test, so no FQN or import needed if not explicitly imported.
        PDAttributeObject result = 
            PDAttributeObject.create(dictionary);
        // Assertions:
        assertInstanceOf(PDDefaultAttributeObject.class, result);
        assertSame(dictionary, result.getCOSObject());
    }
}