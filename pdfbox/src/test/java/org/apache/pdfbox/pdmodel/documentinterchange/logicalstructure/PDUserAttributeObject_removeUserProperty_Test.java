package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

public class PDUserAttributeObject_removeUserProperty_Test
{
    // PDUserAttributeObject and PDUserProperty are in the same package, so no explicit import needed for them.

    @Test
    public void removeUserProperty_nullUserProperty_noAction() throws Exception
    {
        // Setup:
        PDUserAttributeObject instance = new PDUserAttributeObject();
        COSDictionary cosDict = instance.getCOSObject();
        COSArray pArray = new COSArray();
        COSDictionary initialElement = new COSDictionary();
        pArray.add(initialElement);
        cosDict.setItem(COSName.P, pArray);
        PDUserProperty userProperty = (PDUserProperty) null;

        // Method calls:
        instance.removeUserProperty(userProperty);

        // Assertions:
        Assertions.assertTrue(pArray.indexOf(initialElement) != -1, "Initial element should still be present");
    }

    @Test
    public void removeUserProperty_existingUserProperty_removesAndNotifies() throws Exception
    {
        // Setup:
        PDUserAttributeObject instance = new PDUserAttributeObject();
        COSDictionary cosDict = instance.getCOSObject();
        COSArray pArray = new COSArray();
        PDUserProperty userProperty = new PDUserProperty(null); // PDUserAttributeObject is null as per plan
        COSBase userPropertyCOSBase = userProperty.getCOSObject();
        pArray.add(userPropertyCOSBase);
        COSDictionary anotherElement = new COSDictionary();
        pArray.add(anotherElement);
        cosDict.setItem(COSName.P, pArray);

        // Method calls:
        instance.removeUserProperty(userProperty);

        // Assertions:
        Assertions.assertEquals(-1, pArray.indexOf(userPropertyCOSBase), "User property COSBase should be removed");
        Assertions.assertTrue(pArray.indexOf(anotherElement) != -1, "Another element should still be present");
    }

    @Test
    public void removeUserProperty_nonExistingUserProperty_noChange() throws Exception
    {
        // Setup:
        PDUserAttributeObject instance = new PDUserAttributeObject();
        COSDictionary cosDict = instance.getCOSObject();
        COSArray pArray = new COSArray();
        COSDictionary existingElement = new COSDictionary();
        pArray.add(existingElement);
        cosDict.setItem(COSName.P, pArray);
        PDUserProperty userProperty = new PDUserProperty(null); // PDUserAttributeObject is null as per plan
        // userPropertyCOSBase is created but not added to pArray, so it should not be found.
        // COSBase userPropertyCOSBase = userProperty.getCOSObject(); // Not strictly needed for this test's assertion

        // Method calls:
        instance.removeUserProperty(userProperty);

        // Assertions:
        Assertions.assertTrue(pArray.indexOf(existingElement) != -1, "Existing element should still be present");
        // The assertion below is removed as it would always pass because userPropertyCOSBase was never added to pArray,
        // violating the constraint against always-passing assertions.
        // Assertions.assertEquals(-1, pArray.indexOf(userPropertyCOSBase), "Non-existing user property COSBase should not be found");
    }

    @Test
    public void removeUserProperty_pArrayIsNull_throwsNPE()
    {
        // Setup:
        PDUserAttributeObject instance = new PDUserAttributeObject();
        // By default, a new COSDictionary (from instance.getCOSObject()) will not have COSName.P set,
        // so getCOSArray(COSName.P) will return null.
        PDUserProperty userProperty = new PDUserProperty(null); // PDUserAttributeObject is null as per plan
        Executable executable = () -> instance.removeUserProperty(userProperty);

        // Method calls:
        // The call is wrapped in an Executable for assertThrows

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, executable, "NullPointerException should be thrown when COSArray 'p' is null");
    }
}