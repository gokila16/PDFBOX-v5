package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class COSDictionary_setEmbeddedInt_Test {

    @Test
    public void setEmbeddedInt_newEmbeddedDictionaryCreated() throws Exception {
        // Setup:
        org.apache.pdfbox.cos.COSDictionary receiver = new org.apache.pdfbox.cos.COSDictionary();
        org.apache.pdfbox.cos.COSName embeddedDictionaryName = org.apache.pdfbox.cos.COSName.PARAMS;
        org.apache.pdfbox.cos.COSName keyName = org.apache.pdfbox.cos.COSName.SIZE;
        int value = 123;

        // Method calls:
        receiver.setEmbeddedInt(embeddedDictionaryName, keyName, value);

        // Assertions:
        org.apache.pdfbox.cos.COSDictionary embeddedDict = receiver.getCOSDictionary(embeddedDictionaryName);
        Assertions.assertNotNull(embeddedDict);
        Assertions.assertEquals(value, embeddedDict.getInt(keyName));
    }

    @Test
    public void setEmbeddedInt_existingEmbeddedDictionaryUpdated() throws Exception {
        // Setup:
        org.apache.pdfbox.cos.COSDictionary receiver = new org.apache.pdfbox.cos.COSDictionary();
        org.apache.pdfbox.cos.COSName embeddedDictionaryName = org.apache.pdfbox.cos.COSName.PARAMS;
        org.apache.pdfbox.cos.COSName keyName = org.apache.pdfbox.cos.COSName.SIZE;
        int value = 456;
        org.apache.pdfbox.cos.COSDictionary initialEmbeddedDict = new org.apache.pdfbox.cos.COSDictionary();
        receiver.setItem(embeddedDictionaryName, initialEmbeddedDict);

        // Method calls:
        receiver.setEmbeddedInt(embeddedDictionaryName, keyName, value);

        // Assertions:
        org.apache.pdfbox.cos.COSDictionary retrievedEmbeddedDict = receiver.getCOSDictionary(embeddedDictionaryName);
        Assertions.assertSame(initialEmbeddedDict, retrievedEmbeddedDict);
        Assertions.assertEquals(value, retrievedEmbeddedDict.getInt(keyName));
    }
}