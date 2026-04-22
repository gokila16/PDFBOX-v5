package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class COSDictionary_setString_Test {

    @Test
    void setStringWithNonNullValue() throws Exception {
        // Scenario: Verify that a non-null string value is correctly converted to COSString and set in the dictionary.
        // Covers branches: Branch 1 (True)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = new COSName("TestKey");
        String value = "SampleStringValue";

        // Method calls:
        dictionary.setString(key, value);

        // Assertions:
        COSBase retrievedObject = dictionary.getItem(key);
        assertNotNull(retrievedObject);
        assertTrue(retrievedObject instanceof COSString);
        COSString cosString = (COSString) retrievedObject;
        assertEquals(value, cosString.getString());
    }

    @Test
    void setStringWithNullValue() throws Exception {
        // Scenario: Verify that passing a null string value removes the entry from the dictionary.
        // Covers branches: Branch 1 (False)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = new COSName("TestKey");
        String value = null;
        // Optionally, pre-populate the dictionary to ensure removal works
        dictionary.setItem(key, new COSString("InitialValue"));

        // Method calls:
        dictionary.setString(key, value);

        // Assertions:
        COSBase retrievedObject = dictionary.getItem(key);
        assertNull(retrievedObject);
    }
}