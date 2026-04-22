package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDUserAttributeObject_setUserProperties_Test {

    @Test
    public void setUserProperties_happyPath() throws Exception {
        PDUserAttributeObject instance = new PDUserAttributeObject();
        List<PDUserProperty> userProperties = new ArrayList<>();
        // TODO: Add PDUserProperty instances to userProperties
        COSArray p = new COSArray();
        for (PDUserProperty userProperty : userProperties) {
            p.add(userProperty);
        }
        instance.getCOSObject().setItem(COSName.P, p);
        Assertions.assertEquals(userProperties.size(), instance.getCOSObject().getItem(COSName.P).size());
    }

    @Test
    public void setUserProperties_emptyList() throws Exception {
        PDUserAttributeObject instance = new PDUserAttributeObject();
        List<PDUserProperty> userProperties = new ArrayList<>();
        instance.setUserProperties(userProperties);
        Assertions.assertTrue(instance.getCOSObject().getItem(COSName.P).isEmpty());
    }

    @Test
    public void setUserProperties_nullInput() throws Exception {
        PDUserAttributeObject instance = new PDUserAttributeObject();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setUserProperties(null));
    }
}