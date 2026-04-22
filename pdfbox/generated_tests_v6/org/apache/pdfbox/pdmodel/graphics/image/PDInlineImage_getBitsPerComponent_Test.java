package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDInlineImage_getBitsPerComponent_Test {

    private PDInlineImage classUnderTest;

    @Test
    void testGetBitsPerComponentWhenStencil() throws Exception {
        classUnderTest = new PDInlineImage(new COSDictionary(), new byte[0], new PDResources());
        classUnderTest.setStencil(true);
        Assertions.assertEquals(1, classUnderTest.getBitsPerComponent());
    }

    @Test
    void testGetBitsPerComponentWhenNotStencil() throws Exception {
        classUnderTest = new PDInlineImage(new COSDictionary(), new byte[0], new PDResources());
        classUnderTest.setStencil(false);
        COSDictionary parameters = new COSDictionary();
        parameters.setInt(COSName.BPC, 8);
        classUnderTest.parameters = parameters;
        Assertions.assertEquals(8, classUnderTest.getBitsPerComponent());
    }

    @Test
    void testGetBitsPerComponentWithInvalidParameter() throws Exception {
        classUnderTest = new PDInlineImage(new COSDictionary(), new byte[0], new PDResources());
        classUnderTest.setStencil(false);
        COSDictionary parameters = new COSDictionary();
        parameters.setInt(COSName.BPC, -1);
        classUnderTest.parameters = parameters;
        Assertions.assertEquals(-1, classUnderTest.getBitsPerComponent());
    }
}