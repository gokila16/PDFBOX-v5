package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDResources_getProperties_Test {

    @Test
    public void getPropertiesReturnsPropertyListWhenExists() throws Exception {
        PDResources instance = new PDResources();
        COSName name = new COSName("test");
        PDPropertyList propertyList = instance.getProperties(name);
        Assertions.assertNotNull(propertyList);
    }

    @Test
    public void getPropertiesReturnsNullWhenNotExists() throws Exception {
        PDResources instance = new PDResources();
        COSName name = new COSName("nonexistent");
        PDPropertyList propertyList = instance.getProperties(name);
        Assertions.assertNull(propertyList);
    }

    @Test
    public void getPropertiesThrowsNullPointerExceptionWhenNameIsNull() throws Exception {
        PDResources instance = new PDResources();
        Assertions.assertThrows(NullPointerException.class, () -> instance.getProperties((COSName) null));
    }
}