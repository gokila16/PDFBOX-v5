package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDefaultAttributeObject_getAttributeNames_Test {

    @Test
    public void happyPathGetAttributeNames() throws Exception {
        PDDefaultAttributeObject instance = new PDDefaultAttributeObject();
        List<String> attrNames = instance.getAttributeNames();
        Assertions.assertFalse(attrNames.isEmpty(), "Attribute names list should not be empty");
    }

    @Test
    public void edgeCaseGetAttributeNamesEmpty() throws Exception {
        PDDefaultAttributeObject instance = new PDDefaultAttributeObject();
        // TODO: Set up the COS object to have no keys
        List<String> attrNames = instance.getAttributeNames();
        Assertions.assertTrue(attrNames.isEmpty(), "Attribute names list should be empty");
    }

    @Test
    public void exceptionCaseGetAttributeNamesNull() throws Exception {
        PDDefaultAttributeObject instance = new PDDefaultAttributeObject();
        // Set up the COS object to be null
        instance.setCOSObject((COSDictionary) null); // Assuming there's a method to set the COS object
        Assertions.assertThrows(NullPointerException.class, () -> instance.getAttributeNames());
    }
}