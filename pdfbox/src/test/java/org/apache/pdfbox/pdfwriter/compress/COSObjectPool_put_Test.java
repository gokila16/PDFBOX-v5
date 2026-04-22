package org.apache.pdfbox.pdfwriter.compress;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSObjectPool;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class COSObjectPool_put_Test {

    @Test
    public void putNullObjectReturnsNull() throws Exception {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key = new COSObjectKey(0L, 0);
        COSBase object = null;
        // Method calls:
        COSObjectKey result = instance.put(key, object);
        // Assertions:
        assertEquals(null, result);
    }

    @Test
    public void putExistingObjectWithSameKeyReturnsNull() throws Exception {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key1 = new COSObjectKey(1L, 0);
        COSBase object1 = new COSArray();
        instance.put(key1, object1); // Establish the object and key in the pool
        // Method calls:
        COSObjectKey result = instance.put(key1, object1);
        // Assertions:
        assertEquals(null, result);
    }

    @Test
    public void putNullKeyGeneratesNewKey() throws Exception {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key = null;
        COSBase object = new COSArray();
        // Method calls:
        COSObjectKey result = instance.put(key, object);
        // Assertions:
        assertNotNull(result);
        assertEquals(new COSObjectKey(1L, 0), result);
        assertEquals(result, object.getKey());
    }

    @Test
    public void putExistingKeyGeneratesNewKeyForDifferentObject() throws Exception {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key1 = new COSObjectKey(1L, 0);
        COSBase object1 = new COSArray();
        instance.put(key1, object1); // Establish key1 in keyPool
        COSBase object2 = new COSArray(); // A different object
        // Method calls:
        COSObjectKey result = instance.put(key1, object2);
        // Assertions:
        assertNotNull(result);
        assertEquals(new COSObjectKey(2L, 0), result);
        assertEquals(result, object2.getKey());
    }

    @Test
    public void putNewKeyAndObjectReturnsOriginalKey() throws Exception {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key = new COSObjectKey(10L, 0);
        COSBase object = new COSArray();
        // Method calls:
        COSObjectKey result = instance.put(key, object);
        // Assertions:
        assertEquals(key, result);
        assertEquals(key, object.getKey());
    }
}