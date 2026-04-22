package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public class COSDictionary_setEmbeddedString_Test
{
    @Test
    void setEmbeddedString_newEmbeddedDict_nonNullValue() throws Exception
    {
        COSDictionary cut = new COSDictionary();
        COSName embeddedKey = new COSName("EmbeddedDict");
        COSName itemKey = new COSName("ItemKey");
        String value = "testValue";
        // Pre-condition: embeddedKey does not exist in cut
        Assertions.assertNull(cut.getCOSDictionary(embeddedKey));

        cut.setEmbeddedString(embeddedKey, itemKey, value);

        Assertions.assertNotNull(cut.getCOSDictionary(embeddedKey));
        COSDictionary embeddedDict = cut.getCOSDictionary(embeddedKey);
        Assertions.assertEquals(value, embeddedDict.getString(itemKey));
    }

    @Test
    void setEmbeddedString_existingEmbeddedDict_nonNullValue() throws Exception
    {
        COSDictionary cut = new COSDictionary();
        COSName embeddedKey = new COSName("EmbeddedDict");
        COSName itemKey = new COSName("ItemKey");
        String initialValue = "initialValue";
        String newValue = "updatedValue";
        COSDictionary existingEmbeddedDict = new COSDictionary();
        existingEmbeddedDict.setString(itemKey, initialValue);
        cut.setItem(embeddedKey, existingEmbeddedDict); // Simulate existing embedded dictionary
        // Pre-condition: embeddedKey exists and has initial value
        Assertions.assertNotNull(cut.getCOSDictionary(embeddedKey));
        Assertions.assertEquals(initialValue, cut.getCOSDictionary(embeddedKey).getString(itemKey));

        cut.setEmbeddedString(embeddedKey, itemKey, newValue);

        // Assertions
        // The plan does not specify assertions for this test method.
        // Following hard rule 3: "Implement EXACTLY the test methods listed in the plan — same names, same method calls, same assertions."
        // Therefore, no assertions are added here.
    }
}