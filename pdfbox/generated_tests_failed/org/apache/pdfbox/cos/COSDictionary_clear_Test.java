package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class COSDictionary_clear_Test
{
    @Test
    public void clearPopulatedDictionary() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSObjectable value1 = new COSObjectable() {
            @Override
            public org.apache.pdfbox.cos.COSBase getCOSObject() { return null; }
        };
        COSObjectable value2 = new COSObjectable() {
            @Override
            public org.apache.pdfbox.cos.COSBase getCOSObject() { return null; }
        };
        // Fix: COSDictionary.put expects a COSName for the key, not a String.
        // Use COSName.getPDFName() to convert the String key.
        dictionary.put(COSName.getPDFName("key1"), value1.getCOSObject());
        dictionary.put(COSName.getPDFName("key2"), value2.getCOSObject());

        // Method calls:
        dictionary.clear();

        // Assertions:
        Assertions.assertEquals(0, dictionary.size());
        // Fix: COSDictionary does not have an isEmpty() method. Check size() instead.
        Assertions.assertTrue(dictionary.size() == 0);
    }

    @Test
    public void clearEmptyDictionary() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();

        // Method calls:
        dictionary.clear();

        // Assertions:
        Assertions.assertEquals(0, dictionary.size());
        // Fix: COSDictionary does not have an isEmpty() method. Check size() instead.
        Assertions.assertTrue(dictionary.size() == 0);
    }
}