package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDUserAttributeObject_removeUserProperty_Test
{
    // Assuming PDUserAttributeObject and PDUserProperty are available in the classpath
    // and their constructors and methods behave as implied by the test plan.

    @Test
    void removeUserPropertyWithNull() throws Exception
    {
        // Scenario: Verifies that calling removeUserProperty with a null userProperty does nothing and does not throw an exception.
        // Covers branches: Branch 1 (taken)
        // Setup:
        PDUserAttributeObject instance = new PDUserAttributeObject();
        PDUserProperty userProperty = (PDUserProperty) null; // Cast null as per constraint 7

        // Method calls:
        instance.removeUserProperty(userProperty);

        // Assertions:
        // No assertions needed for state change as nothing should happen.
        // The test implicitly passes if no exception is thrown.
    }

    @Test
    void removeExistingUserProperty() throws Exception
    {
        // Scenario: Verifies that an existing user property is successfully removed from the internal COSArray and notifyChanged is called.
        // Covers branches: Branch 1 (not taken), Branch 2 (taken)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        
        // Create the COSDictionary instance that will be added and then removed.
        // This ensures that the same object instance is used for adding and removing.
        COSDictionary actualCosObjectToRemove = new COSDictionary();
        actualCosObjectToRemove.setName(COSName.N, "TestProperty"); // Add some content to make it a valid property
        
        cosArray.add(actualCosObjectToRemove); // Add this specific instance to the array
        dictionary.setItem(COSName.P, cosArray);
        PDUserAttributeObject instance = new PDUserAttributeObject(dictionary);

        // Create PDUserProperty using the *same* COSDictionary instance that is in the array.
        // This ensures that propertyToRemove.getCOSObject() returns actualCosObjectToRemove.
        PDUserProperty propertyToRemove = new PDUserProperty(actualCosObjectToRemove); 

        // Method calls:
        instance.removeUserProperty(propertyToRemove);

        // Assertions:
        // Verify that the specific COSObject instance was removed from the array.
        Assertions.assertEquals(-1, cosArray.indexOf(actualCosObjectToRemove));
        // Verify that notifyChanged was called, indicating a successful modification.
        Assertions.assertTrue(instance.getCOSObject().isNeedToBeUpdated());
    }

    @Test
    void removeNonExistingUserProperty() throws Exception
    {
        // Scenario: Verifies that calling removeUserProperty with a non-existing user property does not modify the internal COSArray and notifyChanged is not called.
        // Covers branches: Branch 1 (not taken), Branch 2 (not taken)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray cosArray = new COSArray();
        
        // Create an existing property and add it to the array
        COSDictionary existingCosObject = new COSDictionary();
        existingCosObject.setName(COSName.N, "ExistingProperty");
        cosArray.add(existingCosObject);
        
        dictionary.setItem(COSName.P, cosArray);
        PDUserAttributeObject instance = new PDUserAttributeObject(dictionary);
        
        // Create a property that is NOT in the array (a distinct COSDictionary instance)
        COSDictionary nonExistingCosObject = new COSDictionary();
        nonExistingCosObject.setName(COSName.N, "NonExistingProperty");
        PDUserProperty propertyToAttemptToRemove = new PDUserProperty(nonExistingCosObject); 
        COSDictionary cosObjectToAttemptToRemove = (COSDictionary) propertyToAttemptToRemove.getCOSObject();

        // Method calls:
        instance.removeUserProperty(propertyToAttemptToRemove);

        // Assertions:
        // Verify that the existing property is still in the array.
        Assertions.assertNotEquals(-1, cosArray.indexOf(existingCosObject));
        // Verify that the non-existing property was never added and is not found.
        Assertions.assertEquals(-1, cosArray.indexOf(cosObjectToAttemptToRemove)); 
        // Verify that notifyChanged was NOT called, as no modification occurred.
        Assertions.assertFalse(instance.getCOSObject().isNeedToBeUpdated());
    }
}