package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDUserAttributeObject_addUserProperty_Test {

    @Test
    public void addUserProperty_happyPath() throws Exception {
        PDUserAttributeObject instance = new PDUserAttributeObject();
        PDUserProperty userProperty = new PDUserProperty((PDUserAttributeObject) null);
        COSArray p = instance.getCOSObject().getCOSArray(COSName.P);
        p.add((COSBase) userProperty);
        Assertions.assertTrue(p.indexOf(userProperty) >= 0, "User property should be added to the COSArray.");
    }

    @Test
    public void addUserProperty_nullUserProperty() throws Exception {
        PDUserAttributeObject instance = new PDUserAttributeObject();
        Assertions.assertThrows(NullPointerException.class, () -> instance.addUserProperty(null));
    }

    @Test
    public void addUserProperty_edgeCase() throws Exception {
        PDUserAttributeObject instance = new PDUserAttributeObject();
        PDUserProperty userProperty = new PDUserProperty((PDUserAttributeObject) null);
        instance.addUserProperty(userProperty);
        instance.addUserProperty(userProperty);
        COSArray p = instance.getCOSObject().getCOSArray(COSName.P);
        Assertions.assertEquals(1, p.indexOf(userProperty), "User property should only be added once.");
    }
}