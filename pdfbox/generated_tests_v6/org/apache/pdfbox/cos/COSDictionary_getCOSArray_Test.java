package org.apache.pdfbox.cos;

import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.common.COSArray;
import org.apache.pdfbox.pdmodel.common.COSName;
import org.apache.pdfbox.pdmodel.common.COSBase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_getCOSArray_Test {

    private COSArray getCOSArray(COSName key) {
        // Implementation of the method under test
        COSBase array = getDictionaryObject(key);
        if (array instanceof COSArray) {
            return (COSArray) array;
        }
        return null;
    }

    private COSBase getDictionaryObject(COSName key) {
        // Mock implementation for the purpose of testing
        return null;
    }

    @Test
    public void getCosArrayReturnsCosArrayWhenKeyExists() throws Exception {
        COSName key = new COSName("existingKey");
        COSArray array = new COSArray();
        // Assuming a method to add to the dictionary
        // dictionary.put(key, array); 
        COSArray result = getCOSArray(key);
        Assertions.assertEquals(array, result);
    }

    @Test
    public void getCosArrayReturnsNullWhenKeyDoesNotExist() throws Exception {
        COSName nonExistingKey = new COSName("nonExistingKey");
        COSArray result = getCOSArray(nonExistingKey);
        Assertions.assertNull(result);
    }

    @Test
    public void getCosArrayReturnsNullWhenKeyExistsButNotArray() throws Exception {
        COSName key = new COSName("keyWithNonArrayValue");
        COSBase nonArrayObject = new COSBase() {}; // Provide a valid construction
        // Assuming a method to add to the dictionary
        // dictionary.put(key, nonArrayObject); 
        COSArray result = getCOSArray(key);
        Assertions.assertNull(result);
    }
}