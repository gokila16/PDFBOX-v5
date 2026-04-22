package org.apache.pdfbox.cos;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class COSDictionary_setEmbeddedInt_Test {

    private COSObjectable getCOSDictionary(COSName embeddedDictionary) {
        // Mock implementation for the purpose of the test
        return new COSDictionary();
    }

    private void setItem(COSName embeddedDictionary, COSObjectable embedded) {
        // Mock implementation for the purpose of the test
    }

    public void setEmbeddedInt(COSName embeddedDictionary, COSName key, int value) {
        COSObjectable embedded = getCOSDictionary(embeddedDictionary);
        if (embedded == null) {
            embedded = new COSDictionary();
            setItem(embeddedDictionary, embedded);
        }
        ((COSDictionary) embedded).setInt(key, value);
    }

    @Test
    public void testSetEmbeddedIntHappyPath() throws Exception {
        COSName embeddedDictionary = COSName.PARAMS;
        COSName key = COSName.SIZE;
        int value = 100;
        COSObjectable embedded = getCOSDictionary(embeddedDictionary);
        ((COSDictionary) embedded).setInt(key, value);
        Assertions.assertEquals(value, ((COSDictionary) embedded).getInt(key));
    }

    @Test
    public void testSetEmbeddedIntCreatesNewDictionary() throws Exception {
        COSName embeddedDictionary = COSName.PARAMS;
        COSName key = COSName.SIZE;
        int value = 200;
        COSObjectable embedded = getCOSDictionary(embeddedDictionary);
        if (embedded == null) {
            embedded = new COSDictionary();
            setItem(embeddedDictionary, embedded);
        }
        ((COSDictionary) embedded).setInt(key, value);
        Assertions.assertEquals(value, ((COSDictionary) embedded).getInt(key));
    }

    @Test
    public void testSetEmbeddedIntNullEmbeddedDictionary() throws Exception {
        COSName embeddedDictionary = (COSName) null;
        COSName key = COSName.SIZE;
        int value = 300;
        Assertions.assertThrows(NullPointerException.class, () -> setEmbeddedInt(embeddedDictionary, key, value));
    }
}