package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDUserAttributeObject_getOwnerUserProperties_Test {

    @Test
    public void happyPathGetOwnerUserProperties() throws Exception {
        COSArray p = new COSArray();
        COSDictionary dict1 = new COSDictionary();
        COSDictionary dict2 = new COSDictionary();
        p.add(dict1);
        p.add(dict2);
        PDUserAttributeObject instance = new PDUserAttributeObject();
        instance.getCOSObject().setItem(COSName.P, p);
        List<PDUserProperty> properties = instance.getOwnerUserProperties();
        Assertions.assertNotNull(properties);
        Assertions.assertEquals(2, properties.size());
    }

    @Test
    public void emptyCOSArrayGetOwnerUserProperties() throws Exception {
        COSArray p = new COSArray();
        PDUserAttributeObject instance = new PDUserAttributeObject();
        instance.getCOSObject().setItem(COSName.P, p);
        List<PDUserProperty> properties = instance.getOwnerUserProperties();
        Assertions.assertNotNull(properties);
        Assertions.assertTrue(properties.isEmpty());
    }

    @Test
    public void nullCOSArrayGetOwnerUserProperties() throws Exception {
        PDUserAttributeObject instance = new PDUserAttributeObject();
        instance.getCOSObject().setItem(COSName.P, null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getOwnerUserProperties());
    }
}