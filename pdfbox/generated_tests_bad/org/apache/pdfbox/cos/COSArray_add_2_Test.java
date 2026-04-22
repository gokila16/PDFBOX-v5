package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
// The following imports are retained as they were in the original test and are used,
// even if technically in the same package or not explicitly listed in SOURCE FILE IMPORTS.
// java.util.ArrayList and java.util.List are removed as they are no longer used.
// COSObjectKey and COSString are removed as they are no longer used.
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSObject;

public class COSArray_add_2_Test
{
    @Test
    public void addDirectDictionaryAtStart() throws Exception
    {
        // Setup:
        // A COSDictionary created this way is 'direct' and has no key by default.
        // This will cause the 'else' branch of the add method to be executed.
        COSDictionary dict = new COSDictionary();
        COSArray cosArray = new COSArray();

        // Call method under test:
        cosArray.add(0, dict);

        // Assertions:
        Assertions.assertEquals(1, cosArray.size(), "COSArray should contain one element.");
        COSBase retrievedBase = cosArray.get(0);
        
        // Assert that the added object is the original dictionary itself,
        // as it should not have been wrapped in a COSObject (because it's direct and has no key).
        Assertions.assertFalse(retrievedBase instanceof COSObject, "The added object should NOT be wrapped in a COSObject.");
        Assertions.assertSame(dict, retrievedBase, "The retrieved object should be the original COSDictionary.");
    }
}