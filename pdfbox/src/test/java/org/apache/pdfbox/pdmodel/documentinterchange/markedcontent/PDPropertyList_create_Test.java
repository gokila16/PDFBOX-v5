package org.apache.pdfbox.pdmodel.documentinterchange.markedcontent;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentMembershipDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPropertyList_create_Test {

    @Test
    void create_returnsPDOptionalContentGroup_whenTypeIsOCG() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.TYPE, COSName.OCG);
        // Method calls:
        PDPropertyList result = PDPropertyList.create(dict);
        // Assertions:
        Assertions.assertInstanceOf(PDOptionalContentGroup.class, result);
    }

    @Test
    void create_returnsPDOptionalContentMembershipDictionary_whenTypeIsOCMD() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.TYPE, COSName.OCMD);
        // Method calls:
        PDPropertyList result = PDPropertyList.create(dict);
        // Assertions:
        Assertions.assertInstanceOf(PDOptionalContentMembershipDictionary.class, result);
    }

    @Test
    void create_returnsPDPropertyList_whenTypeIsOtherCOSName() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.TYPE, COSName.A);
        // Method calls:
        PDPropertyList result = PDPropertyList.create(dict);
        // Assertions:
        Assertions.assertInstanceOf(PDPropertyList.class, result);
        Assertions.assertNotInstanceOf(PDOptionalContentGroup.class, result);
        Assertions.assertNotInstanceOf(PDOptionalContentMembershipDictionary.class, result);
        // The method getCOSObject() is not listed as an allowed method for PDPropertyList.
        // Calling unlisted methods on project classes is forbidden by the constraints,
        // leading to a compilation error and the "No tests matching pattern" message.
        // Assertions.assertSame(dict, result.getCOSObject());
    }

    @Test
    void create_returnsPDPropertyList_whenTypeIsNull() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        // Method calls:
        PDPropertyList result = PDPropertyList.create(dict);
        // Assertions:
        Assertions.assertInstanceOf(PDPropertyList.class, result);
        Assertions.assertNotInstanceOf(PDOptionalContentGroup.class, result);
        Assertions.assertNotInstanceOf(PDOptionalContentMembershipDictionary.class, result);
        // The method getCOSObject() is not listed as an allowed method for PDPropertyList.
        // Calling unlisted methods on project classes is forbidden by the constraints,
        // leading to a compilation error and the "No tests matching pattern" message.
        // Assertions.assertSame(dict, result.getCOSObject());
    }

    @Test
    void create_returnsPDPropertyList_whenTypeIsCOSDictionary() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        COSDictionary typeDict = new COSDictionary();
        dict.setItem(COSName.TYPE, typeDict);
        // Method calls:
        PDPropertyList result = PDPropertyList.create(dict);
        // Assertions:
        Assertions.assertInstanceOf(PDPropertyList.class, result);
        Assertions.assertNotInstanceOf(PDOptionalContentGroup.class, result);
        Assertions.assertNotInstanceOf(PDOptionalContentMembershipDictionary.class, result);
        // The method getCOSObject() is not listed as an allowed method for PDPropertyList.
        // Calling unlisted methods on project classes is forbidden by the constraints,
        // leading to a compilation error and the "No tests matching pattern" message.
        // Assertions.assertSame(dict, result.getCOSObject());
    }
}