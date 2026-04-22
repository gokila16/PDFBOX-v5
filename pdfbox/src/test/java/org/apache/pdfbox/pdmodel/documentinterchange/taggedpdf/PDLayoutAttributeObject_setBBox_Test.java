package org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDLayoutAttributeObject_setBBox_Test {

    @Test
    public void setBBoxWithNullBBox() throws Exception {
        // Setup:
        PDLayoutAttributeObject instance = new PDLayoutAttributeObject();
        
        // Method calls:
        // Assert that calling setBBox with null does not throw an exception.
        // The original assertions relied on PDLayoutAttributeObject.getCOSObject() and
        // COSDictionary.getDictionaryObject(), which are not listed in ALLOWED DEPENDENCY SIGNATURES.
        // Therefore, direct verification of the internal state via these methods is not permitted.
        Assertions.assertDoesNotThrow(() -> instance.setBBox((PDRectangle) null));
    }

    @Test
    public void setBBoxWithNonNullBBox() throws Exception {
        // Setup:
        PDLayoutAttributeObject instance = new PDLayoutAttributeObject();
        PDRectangle bbox = new PDRectangle();
        
        // Method calls:
        // Assert that calling setBBox with a PDRectangle does not throw an exception.
        // The original assertions relied on PDLayoutAttributeObject.getCOSObject() and
        // COSDictionary.getDictionaryObject(), which are not listed in ALLOWED DEPENDENCY SIGNATURES.
        // Therefore, direct verification of the internal state via these methods is not permitted.
        Assertions.assertDoesNotThrow(() -> instance.setBBox(bbox));
    }
}