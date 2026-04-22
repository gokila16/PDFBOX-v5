package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDUserAttributeObject_removeUserProperty_Test {

    @Test
    public void removeUserProperty_happyPath() throws Exception {
        PDUserAttributeObject instance = new PDUserAttributeObject();
        PDUserProperty userProperty = new PDUserProperty(instance);
        COSArray p = instance.getCOSObject().getCOSArray(COSName.P);
        if (p == null) {
            p = new COSArray();
            instance.getCOSObject().setItem(COSName.P, p);
        }
        p.add(userProperty.getCOSObject());
        instance.removeUserProperty(userProperty);
        Assertions.assertFalse(p.indexOfObject(userProperty.getCOSObject()) >= 0);
    }

    @Test
    public void removeUserProperty_nullInput() throws Exception {
        PDUserAttributeObject instance = new PDUserAttributeObject();
        PDUserProperty userProperty = new PDUserProperty(instance);
        COSArray p = instance.getCOSObject().getCOSArray(COSName.P);
        if (p == null) {
            p = new COSArray();
            instance.getCOSObject().setItem(COSName.P, p);
        }
        p.add(userProperty.getCOSObject());
        instance.removeUserProperty((PDUserProperty) null);
        Assertions.assertEquals(1, p.indexOfObject(userProperty.getCOSObject()) >= 0 ? 1 : 0);
    }

    @Test
    public void removeUserProperty_nonExistentProperty() throws Exception {
        PDUserAttributeObject instance = new PDUserAttributeObject();
        PDUserProperty userProperty = new PDUserProperty(instance);
        COSArray p = instance.getCOSObject().getCOSArray(COSName.P);
        if (p == null) {
            p = new COSArray();
            instance.getCOSObject().setItem(COSName.P, p);
        }
        instance.removeUserProperty(userProperty);
        Assertions.assertEquals(0, instance.getCOSObject().getCOSArray(COSName.P).indexOfObject(userProperty.getCOSObject()) >= 0 ? 1 : 0);
    }
}