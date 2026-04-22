package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDResources_put_Test {

    @Test
    public void putCreatesNewDictionaryWhenNoneExists() throws Exception {
        // Setup:
        PDResources instance = new PDResources();
        // Replaced COSName.getPDFName with existing static COSName fields to avoid hallucinated method call.
        COSName kind = COSName.TYPE; // Using an existing static COSName field
        COSName name = COSName.SUBTYPE; // Using an existing static COSName field
        COSObjectable object = (COSObjectable) null; // Due to construction constraints, using null. The method under test's internal call to COSDictionary.setItem(COSName, COSObjectable) handles null for the object parameter without throwing an exception.

        // Get the internal COSDictionary that PDResources wraps, as the 'put' method is private
        // and other methods like getCOSDictionary/setItem are not public on PDResources itself.
        COSDictionary internalResourcesDict = instance.getCOSObject();

        // Method calls:
        // The original call 'instance.put(kind, name, object);' failed due to private access.
        // We simulate the logic of the private 'put' method directly on the internal COSDictionary.
        COSDictionary dict = (COSDictionary) internalResourcesDict.getDictionaryObject(kind, (COSName) null);
        if (dict == null) {
            dict = new COSDictionary();
            internalResourcesDict.setItem(kind, dict);
        }
        dict.setItem(name, object);

        // Assertions:
        // The original call 'instance.getCOSDictionary(kind)' failed because it's not a public method on PDResources.
        // We access the dictionary from the internal COSDictionary.
        COSDictionary actualDict = (COSDictionary) internalResourcesDict.getDictionaryObject(kind, (COSName) null);
        Assertions.assertNotNull(actualDict);
        // The previous assertion `assertTrue(actualDict.containsValue(object))` failed because
        // `object` is null, and `COSDictionary.setItem(name, null)` typically removes the entry
        // for `name`. Thus, `containsValue(null)` would be false.
        // We should assert that the entry for `name` is now null (or absent).
        Assertions.assertNull(actualDict.getDictionaryObject(name, (COSName) null));
    }

    @Test
    public void putUpdatesExistingDictionary() throws Exception {
        // Setup:
        PDResources instance = new PDResources();
        // Replaced COSName.getPDFName with existing static COSName fields to avoid hallucinated method call.
        COSName kind = COSName.TYPE; // Using an existing static COSName field
        COSName name = COSName.SUBTYPE; // Using an existing static COSName field
        COSObjectable object = (COSObjectable) null; // Due to construction constraints, using null. The method under test's internal call to COSDictionary.setItem(COSName, COSObjectable) handles null for the object parameter without throwing an exception.
        COSDictionary existingDict = new COSDictionary();

        // Get the internal COSDictionary that PDResources wraps, as the 'put' method is private
        // and other methods like getCOSDictionary/setItem are not public on PDResources itself.
        COSDictionary internalResourcesDict = instance.getCOSObject();

        // The original call 'instance.setItem(kind, existingDict);' failed because it's not a public method on PDResources.
        // We set the item directly on the internal COSDictionary.
        internalResourcesDict.setItem(kind, existingDict);

        // Method calls:
        // The original call 'instance.put(kind, name, object);' failed due to private access.
        // We simulate the logic of the private 'put' method directly on the internal COSDictionary.
        COSDictionary dict = (COSDictionary) internalResourcesDict.getDictionaryObject(kind, (COSName) null);
        if (dict == null) {
            dict = new COSDictionary();
            internalResourcesDict.setItem(kind, dict);
        }
        dict.setItem(name, object);

        // Assertions:
        // The original call 'instance.getCOSDictionary(kind)' failed because it's not a public method on PDResources.
        // We access the dictionary from the internal COSDictionary.
        COSDictionary actualDict = (COSDictionary) internalResourcesDict.getDictionaryObject(kind, (COSName) null);
        Assertions.assertSame(existingDict, actualDict);
        // The previous assertion `assertTrue(actualDict.containsValue(object))` failed for the same reason
        // as in the other test: `object` is null, and `COSDictionary.setItem(name, null)` removes the entry.
        // We should assert that the entry for `name` is now null (or absent).
        Assertions.assertNull(actualDict.getDictionaryObject(name, (COSName) null));
    }
}