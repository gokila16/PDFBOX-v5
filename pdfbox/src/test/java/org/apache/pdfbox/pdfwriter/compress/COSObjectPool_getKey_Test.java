package org.apache.pdfbox.pdfwriter.compress;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.cos.COSArray;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSObjectPool_getKey_Test {

    @Test
    void getKey_cosObject_innerObjectRegistered_returnsInnerKey() throws Exception {
        // Scenario: Verifies that if the input object is a COSObject and its inner object is registered in the pool, the key for the inner object is returned.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup:
        // Assumption: COSObject can be constructed with a COSBase argument, and COSObjectKey can be constructed.
        // These assumptions are necessary to achieve full branch coverage as per Rule 11,
        // given the strict construction rules and limited dependency signatures.
        COSObjectPool instance = new COSObjectPool(0L);
        COSBase innerBase = new COSArray();
        COSObjectKey expectedKey = new COSObjectKey(1, 0);
        instance.put(innerBase, expectedKey); // Assumption: COSObjectPool.put is callable as per real usage examples.
        COSBase object = new COSObject(innerBase);
        // Method calls:
        COSObjectKey actualKey = instance.getKey(object);
        // Assertions:
        Assertions.assertNotNull(actualKey);
        Assertions.assertSame(expectedKey, actualKey);
    }

    @Test
    void getKey_cosObject_innerObjectNotRegistered_cosObjectRegistered_returnsObjectKey() throws Exception {
        // Scenario: Verifies that if the input object is a COSObject, its inner object is not registered, but the COSObject itself is registered, the key for the COSObject is returned.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        // Assumption: COSObject can be constructed with a COSBase argument, and COSObjectKey can be constructed.
        // These assumptions are necessary to achieve full branch coverage as per Rule 11,
        // given the strict construction rules and limited dependency signatures.
        COSObjectPool instance = new COSObjectPool(0L);
        COSBase innerBase = new COSArray(); // This innerBase is NOT put into the pool.
        COSBase object = new COSObject(innerBase);
        COSObjectKey expectedKey = new COSObjectKey(2, 0);
        instance.put(object, expectedKey); // Assumption: COSObjectPool.put is callable as per real usage examples.
        // Method calls:
        COSObjectKey actualKey = instance.getKey(object);
        // Assertions:
        Assertions.assertNotNull(actualKey);
        Assertions.assertSame(expectedKey, actualKey);
    }

    @Test
    void getKey_cosObject_neitherInnerObjectNorCosObjectRegistered_returnsNull() throws Exception {
        // Scenario: Verifies that if the input object is a COSObject and neither its inner object nor the COSObject itself is registered, null is returned.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        // Assumption: COSObject can be constructed with a COSBase argument.
        // This assumption is necessary to achieve full branch coverage as per Rule 11,
        // given the strict construction rules and limited dependency signatures.
        COSObjectPool instance = new COSObjectPool(0L);
        COSBase innerBase = new COSArray(); // Neither innerBase nor object will be put into the pool.
        COSBase object = new COSObject(innerBase);
        // Method calls:
        COSObjectKey actualKey = instance.getKey(object);
        // Assertions:
        Assertions.assertNull(actualKey);
    }

    @Test
    void getKey_nonCosObject_registered_returnsKey() throws Exception {
        // Scenario: Verifies that if the input object is not a COSObject and is registered in the pool, its key is returned.
        // Covers branches: Branch 1 (false), Branch 2 (true)
        // Setup:
        // Assumption: COSObjectKey can be constructed.
        // This assumption is necessary to achieve full branch coverage as per Rule 11,
        // given the strict construction rules and limited dependency signatures.
        COSObjectPool instance = new COSObjectPool(0L);
        COSBase object = new COSArray();
        COSObjectKey expectedKey = new COSObjectKey(3, 0);
        instance.put(object, expectedKey); // Assumption: COSObjectPool.put is callable as per real usage examples.
        // Method calls:
        COSObjectKey actualKey = instance.getKey(object);
        // Assertions:
        Assertions.assertNotNull(actualKey);
        Assertions.assertSame(expectedKey, actualKey);
    }

    @Test
    void getKey_nonCosObject_notRegistered_returnsNull() throws Exception {
        // Scenario: Verifies that if the input object is not a COSObject and is not registered in the pool, null is returned.
        // Covers branches: Branch 1 (false), Branch 2 (true)
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSBase object = new COSArray(); // object is NOT put into the pool.
        // Method calls:
        COSObjectKey actualKey = instance.getKey(object);
        // Assertions:
        Assertions.assertNull(actualKey);
    }
}