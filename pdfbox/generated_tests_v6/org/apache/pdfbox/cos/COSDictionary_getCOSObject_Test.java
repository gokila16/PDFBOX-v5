package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_getCOSObject_Test {

    private COSDictionary trailerDict = new COSDictionary();

    @Test
    public void testGetCOSObjectHappyPath() throws Exception {
        COSName key = new COSName("validKey");
        COSObject expectedObject = new COSObject(new COSBase() {}); // Assuming COSBase is an abstract class
        trailerDict.put(key, expectedObject);
        COSObject actualObject = trailerDict.getCOSObject(key);
        Assertions.assertEquals(expectedObject, actualObject);
    }

    @Test
    public void testGetCOSObjectKeyNotFound() throws Exception {
        COSName key = new COSName("nonExistentKey");
        COSObject actualObject = trailerDict.getCOSObject(key);
        Assertions.assertNull(actualObject);
    }

    @Test
    public void testGetCOSObjectWithNullKey() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> trailerDict.getCOSObject((COSName) null));
    }
}