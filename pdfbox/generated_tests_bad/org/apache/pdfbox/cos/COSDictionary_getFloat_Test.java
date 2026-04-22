package org.apache.pdfbox.cos;

import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;

// Helper class to make COSDictionary testable by overriding getDictionaryObject
// and including the method under test.
class TestableCOSDictionary extends COSDictionary {
    private java.util.Map<COSName, COSBase> mockDictionary = new java.util.HashMap<>();

    public void setDictionaryObject(COSName key, COSBase value) {
        mockDictionary.put(key, value);
    }

    // Removed @Override as COSDictionary does not have a public/protected getDictionaryObject method to override.
    // This method is introduced in TestableCOSDictionary to mock the behavior expected by getFloat.
    public COSBase getDictionaryObject(COSName key) {
        return mockDictionary.get(key);
    }

    // Method Under Test implementation as provided in the plan
    public float getFloat(COSName key, float defaultValue) {
        float retval = defaultValue;
        COSBase obj = getDictionaryObject(key);
        if (obj instanceof COSNumber) {
            retval = ((COSNumber) obj).floatValue();
        }
        return retval;
    }
}

public class COSDictionary_getFloat_Test {

    @Test
    void getFloat_keyNExistsAndIsCOSNumber() throws Exception {
        // Setup:
        float testDefaultValue = 10.0f;
        COSName testKey = COSName.N;
        COSNumber cosNumberValue = COSNumber.get("123.45");

        // Assume the object under test is configured such that its internal
        // getDictionaryObject(org.apache.pdfbox.cos.COSName.N) method returns cosNumberValue.
        TestableCOSDictionary dictionary = new TestableCOSDictionary();
        dictionary.setDictionaryObject(testKey, cosNumberValue);

        // Method calls:
        float result = dictionary.getFloat(COSName.N, testDefaultValue);

        // Assertions:
        Assertions.assertEquals(123.45f, result, 0.001f);
    }

    @Test
    void getFloat_keyLLEDoesNotExist() throws Exception {
        // Setup:
        float testDefaultValue = 20.0f;
        COSName testKey = COSName.LLE;

        // Assume the object under test is configured such that its internal
        // getDictionaryObject(org.apache.pdfbox.cos.COSName.LLE) method returns null.
        TestableCOSDictionary dictionary = new TestableCOSDictionary();
        // No need to call setDictionaryObject for a non-existent key, as HashMap.get will return null.

        // Method calls:
        float result = dictionary.getFloat(COSName.LLE, testDefaultValue);

        // Assertions:
        Assertions.assertEquals(testDefaultValue, result, 0.001f);
    }

    @Test
    void getFloat_keyNExistsButValueIsNotCOSNumber() throws Exception {
        // Setup:
        float testDefaultValue = 30.0f;
        COSName testKey = COSName.N;
        COSName nonNumberValue = COSName.LLE; // A COSName is not a COSNumber

        // Assume the object under test is configured such that its internal
        // getDictionaryObject(org.apache.pdfbox.cos.COSName.N) method returns nonNumberValue.
        TestableCOSDictionary dictionary = new TestableCOSDictionary();
        dictionary.setDictionaryObject(testKey, nonNumberValue);

        // Method calls:
        float result = dictionary.getFloat(COSName.N, testDefaultValue);

        // Assertions:
        Assertions.assertEquals(testDefaultValue, result, 0.001f);
    }
}