package org.apache.pdfbox.pdfwriter.compress;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSObjectKey;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// Assuming COSObjectPool is defined in this package or accessible.
// For compilation purposes, a minimal mock-like definition might be needed if not available in classpath,
// but the instructions say "Do NOT recreate or redefine any production class."
// So, we assume the actual PDFBox classes are on the classpath.

public class COSObjectPool_contains_Test {

    // Test 1: containsCOSObjectWithWrappedBaseInPool
    @Test
    void containsCOSObjectWithWrappedBaseInPool() throws Exception {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        org.apache.pdfbox.cos.COSArray array1 = new org.apache.pdfbox.cos.COSArray();
        COSObject cosObject1 = new COSObject(array1);
        COSObjectKey key1 = new COSObjectKey(1, 0);
        instance.put(key1, array1); // Put the wrapped base into the pool

        // Method calls:
        boolean result = instance.contains(cosObject1);

        // Assertions:
        Assertions.assertTrue(result);
    }

    // Test 2: containsCOSObjectWithObjectItselfInPool
    @Test
    void containsCOSObjectWithObjectItselfInPool() throws Exception {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        org.apache.pdfbox.cos.COSArray array1 = new org.apache.pdfbox.cos.COSArray();
        COSObject cosObject1 = new COSObject(array1);
        COSObjectKey key1 = new COSObjectKey(1, 0);
        instance.put(key1, cosObject1); // Put the COSObject itself into the pool

        // Method calls:
        boolean result = instance.contains(cosObject1);

        // Assertions:
        Assertions.assertTrue(result);
    }

    // Test 3: doesNotContainCOSObjectNotInPool
    @Test
    void doesNotContainCOSObjectNotInPool() throws Exception {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        org.apache.pdfbox.cos.COSArray array1 = new org.apache.pdfbox.cos.COSArray();
        COSObject cosObject1 = new COSObject(array1);
        // Nothing is put into the pool

        // Method calls:
        boolean result = instance.contains(cosObject1);

        // Assertions:
        Assertions.assertFalse(result);
    }

    // Test 4: containsNonCOSObjectInPool
    @Test
    void containsNonCOSObjectInPool() throws Exception {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        org.apache.pdfbox.cos.COSArray array1 = new org.apache.pdfbox.cos.COSArray();
        COSObjectKey key1 = new COSObjectKey(1, 0);
        instance.put(key1, array1); // Put the non-COSObject COSBase into the pool

        // Method calls:
        boolean result = instance.contains(array1);

        // Assertions:
        Assertions.assertTrue(result);
    }

    // Test 5: doesNotContainNonCOSObjectNotInPool
    @Test
    void doesNotContainNonCOSObjectNotInPool() throws Exception {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        org.apache.pdfbox.cos.COSArray array1 = new org.apache.pdfbox.cos.COSArray();
        // Nothing is put into the pool

        // Method calls:
        boolean result = instance.contains(array1);

        // Assertions:
        Assertions.assertFalse(result);
    }

    // Test 6: containsNullObject
    @Test
    void containsNullObject() throws Exception {
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSBase nullObject = null;
        // Nothing is put into the pool

        // Method calls:
        boolean result = instance.contains(nullObject);

        // Assertions:
        Assertions.assertFalse(result);
    }
}