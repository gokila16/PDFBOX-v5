package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDUserAttributeObject_addUserProperty_Test {

    @Test
    void addUserPropertyThrowsNPEWhenPNotInitialized() throws Exception {
        // Setup:
        org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDUserAttributeObject instance = new org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDUserAttributeObject();
        org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDUserProperty userProperty = new org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDUserProperty((PDUserAttributeObject)null);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.addUserProperty(userProperty));
    }
}