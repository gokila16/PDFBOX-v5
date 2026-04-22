package org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDLayoutAttributeObject_setBBox_Test {

    @Test
    public void setBBox_happyPath() throws Exception {
        PDLayoutAttributeObject instance = new PDLayoutAttributeObject();
        PDRectangle bbox = new PDRectangle();
        instance.setBBox(bbox);
        Assertions.assertNotNull(instance.getCOSObject().getDictionaryObject("BBOX"));
    }

    @Test
    public void setBBox_nullInput() throws Exception {
        PDLayoutAttributeObject instance = new PDLayoutAttributeObject();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setBBox((PDRectangle) null));
    }

    @Test
    public void setBBox_edgeCase() throws Exception {
        PDLayoutAttributeObject instance = new PDLayoutAttributeObject();
        PDRectangle bbox = new PDRectangle(0, 0, 0, 0);
        instance.setBBox(bbox);
        Assertions.assertNotNull(instance.getCOSObject().getDictionaryObject("BBOX"));
    }
}