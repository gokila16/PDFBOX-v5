package org.apache.pdfbox.pdfwriter.compress;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.cos.COSArray;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class COSObjectPool_contains_Test {

    @Test
    void containsReturnsTrueForRegisteredCOSObject() throws Exception {
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key = new COSObjectKey(1, 0);
        COSObject cosObject = new COSObject(new COSArray(), key); // Corrected constructor usage
        instance.objectPool.put(key, cosObject.getObject()); // Assuming objectPool is accessible for setup
        boolean result = instance.contains(cosObject);
        assertTrue(result, "Expected contains to return true for a registered COSObject.");
    }

    @Test
    void containsReturnsTrueForRegisteredCOSBase() throws Exception {
        COSObjectPool instance = new COSObjectPool(0L);
        COSBase object = new COSArray(); // Using the provided construction statement
        instance.objectPool.put(object, object); // Assuming objectPool is accessible for setup
        boolean result = instance.contains(object);
        assertTrue(result, "Expected contains to return true for a registered COSBase object.");
    }

    @Test
    void containsReturnsFalseForUnregisteredCOSBase() throws Exception {
        COSObjectPool instance = new COSObjectPool(0L);
        COSBase object = new COSArray(); // Using the provided construction statement
        boolean result = instance.contains(object);
        assertFalse(result, "Expected contains to return false for an unregistered COSBase object.");
    }
}