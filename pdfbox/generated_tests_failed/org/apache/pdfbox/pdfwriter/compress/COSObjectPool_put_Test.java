package org.apache.pdfbox.pdfwriter.compress;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdfwriter.compress.COSObjectPool; // Corrected import path
import java.util.HashMap;
import java.util.Map;

class COSObjectPool_put_Test
{
    @Test
    void putWithNullObject() throws Exception
    {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key = new COSObjectKey(0L, 0);
        COSBase object = null;

        // Method calls:
        COSObjectKey actualKey = instance.put(key, object);

        // Assertions:
        Assertions.assertEquals(null, actualKey);
    }

    @Test
    void putWithExistingObjectAndMatchingKey() throws Exception
    {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key1 = new COSObjectKey(1L, 0);
        COSBase object1 = new COSArray();
        COSObjectKey initialKey = instance.put(key1, object1); // Pre-populate the pool
        COSObjectKey key = key1; // Use the same key
        COSBase object = object1; // Use the same object

        // Method calls:
        COSObjectKey actualKey = instance.put(key, object);

        // Assertions:
        Assertions.assertEquals(null, actualKey);
        Assertions.assertTrue(instance.contains(object));
        Assertions.assertTrue(instance.contains(key));
        Assertions.assertSame(key1, instance.getKey(object));
    }

    @Test
    void putWithExistingObjectAndNonMatchingKey() throws Exception
    {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key1 = new COSObjectKey(1L, 0);
        COSBase object1 = new COSArray();
        COSObjectKey initialKey = instance.put(key1, object1); // Pre-populate with key1, object1
        COSObjectKey key = new COSObjectKey(2L, 0); // New key, different from key1
        COSBase object = object1; // Use the same object as before

        // Method calls:
        COSObjectKey actualKey = instance.put(key, object);

        // Assertions:
        Assertions.assertNotNull(actualKey);
        Assertions.assertSame(key, actualKey);
        Assertions.assertEquals(2L, actualKey.getNumber());
        Assertions.assertEquals(2L, instance.getHighestXRefObjectNumber());
        Assertions.assertTrue(instance.contains(object));
        Assertions.assertTrue(instance.contains(key));
        Assertions.assertSame(key, instance.getKey(object));
        Assertions.assertFalse(instance.contains(key1)); // key1 should no longer be associated with object1 in objectPool
    }

    @Test
    void putWithNewObjectAndNullKey() throws Exception
    {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key = null;
        COSBase object = new COSArray();

        // Method calls:
        COSObjectKey actualKey = instance.put(key, object);

        // Assertions:
        Assertions.assertNotNull(actualKey);
        Assertions.assertEquals(1L, actualKey.getNumber());
        Assertions.assertEquals(0, actualKey.getGeneration());
        Assertions.assertEquals(1L, instance.getHighestXRefObjectNumber());
        Assertions.assertTrue(instance.contains(object));
        Assertions.assertTrue(instance.contains(actualKey));
        Assertions.assertSame(actualKey, instance.getKey(object));
        Assertions.assertSame(actualKey, object.getKey());
    }

    @Test
    void putWithNewObjectAndContainedKey() throws Exception
    {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key1 = new COSObjectKey(1L, 0);
        COSBase object1 = new COSArray();
        COSObjectKey initialKey = instance.put(key1, object1); // Pre-populate to make key1 "contained"
        COSObjectKey key = key1; // Use the key that is already contained
        COSBase object = new COSArray(); // A new object

        // Method calls:
        COSObjectKey actualKey = instance.put(key, object);

        // Assertions:
        Assertions.assertNotNull(actualKey);
        Assertions.assertEquals(2L, actualKey.getNumber()); // highestXRefObjectNumber was 1, now increments to 2
        Assertions.assertEquals(0, actualKey.getGeneration());
        Assertions.assertEquals(2L, instance.getHighestXRefObjectNumber());
        Assertions.assertTrue(instance.contains(object));
        Assertions.assertTrue(instance.contains(actualKey));
        Assertions.assertSame(actualKey, instance.getKey(object));
        Assertions.assertSame(actualKey, object.getKey());
        Assertions.assertNotSame(key1, actualKey); // The returned key should be a newly generated one
    }

    @Test
    void putWithNewObjectAndNewKey() throws Exception
    {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key = new COSObjectKey(5L, 0);
        COSBase object = new COSArray();

        // Method calls:
        COSObjectKey actualKey = instance.put(key, object);

        // Assertions:
        Assertions.assertNotNull(actualKey);
        Assertions.assertSame(key, actualKey);
        Assertions.assertEquals(5L, actualKey.getNumber());
        Assertions.assertEquals(5L, instance.getHighestXRefObjectNumber()); // highestXRefObjectNumber updated to max(5, 0)
        Assertions.assertTrue(instance.contains(object));
        Assertions.assertTrue(instance.contains(key));
        Assertions.assertSame(key, instance.getKey(object));
        Assertions.assertSame(key, object.getKey());
    }

    @Test
    void putWithNewObjectAndNewKeyHigherThanHighestXRef() throws Exception
    {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key1 = new COSObjectKey(2L, 0);
        COSBase object1 = new COSArray();
        COSObjectKey initialKey1 = instance.put(key1, object1); // Sets highestXRefObjectNumber to 2
        COSObjectKey key = new COSObjectKey(10L, 0); // Key number higher than 2
        COSBase object = new COSArray();

        // Method calls:
        COSObjectKey actualKey = instance.put(key, object);

        // Assertions:
        Assertions.assertNotNull(actualKey);
        Assertions.assertSame(key, actualKey);
        Assertions.assertEquals(10L, actualKey.getNumber());
        Assertions.assertEquals(10L, instance.getHighestXRefObjectNumber()); // highestXRefObjectNumber updated to max(10, 2)
        Assertions.assertTrue(instance.contains(object));
        Assertions.assertTrue(instance.contains(key));
        Assertions.assertSame(key, instance.getKey(object));
        Assertions.assertSame(key, object.getKey());
    }

    @Test
    void putWithNewObjectAndNewKeyLowerThanHighestXRef() throws Exception
    {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key1 = new COSObjectKey(10L, 0);
        COSBase object1 = new COSArray();
        COSObjectKey initialKey1 = instance.put(key1, object1); // Sets highestXRefObjectNumber to 10
        COSObjectKey key = new COSObjectKey(5L, 0); // Key number lower than 10
        COSBase object = new COSArray();

        // Method calls:
        COSObjectKey actualKey = instance.put(key, object);

        // Assertions:
        Assertions.assertNotNull(actualKey);
        Assertions.assertSame(key, actualKey);
        Assertions.assertEquals(5L, actualKey.getNumber());
        Assertions.assertEquals(10L, instance.getHighestXRefObjectNumber()); // highestXRefObjectNumber remains 10 (max(5, 10))
        Assertions.assertTrue(instance.contains(object));
        Assertions.assertTrue(instance.contains(key));
        Assertions.assertSame(key, instance.getKey(object));
        Assertions.assertSame(key, object.getKey());
    }
}