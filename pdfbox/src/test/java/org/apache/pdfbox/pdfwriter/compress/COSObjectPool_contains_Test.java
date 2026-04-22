package org.apache.pdfbox.pdfwriter.compress;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSObjectPool;

public class COSObjectPool_contains_Test {

    @Test
    public void containsCOSObjectWithInnerObjectInPool() throws Exception {
        // Scenario: Verifies that the method returns true when the input is a COSObject and its wrapped COSBase is present in the pool.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSArray innerObject = new COSArray();
        instance.put(innerObject);
        COSObject object = new COSObject(innerObject);
        // Method calls:
        boolean result = instance.contains(object);
        // Assertions:
        assertTrue(result);
    }

    @Test
    public void containsCOSObjectWithInnerObjectNotInPoolButCOSObjectInPool() throws Exception {
        // Scenario: Verifies that the method returns true when the input is a COSObject, its wrapped COSBase is not in the pool, but the COSObject itself is in the pool.
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 3 (true)
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSArray innerObject = new COSArray();
        COSObject object = new COSObject(innerObject);
        instance.put(object);
        // Method calls:
        boolean result = instance.contains(object);
        // Assertions:
        assertTrue(result);
    }

    @Test
    public void doesNotContainCOSObjectWhenNeitherInnerObjectNorCOSObjectInPool() throws Exception {
        // Scenario: Verifies that the method returns false when the input is a COSObject, and neither its wrapped COSBase nor the COSObject itself is in the pool.
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 3 (false)
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSArray innerObject = new COSArray();
        COSObject object = new COSObject(innerObject);
        // Method calls:
        boolean result = instance.contains(object);
        // Assertions:
        assertFalse(result);
    }

    @Test
    public void containsNonCOSObjectWhenObjectInPool() throws Exception {
        // Scenario: Verifies that the method returns true when the input is a COSBase (not a COSObject) and it is present in the pool.
        // Covers branches: Branch 1 (false), Branch 3 (true)
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSBase object = new COSArray();
        instance.put(object);
        // Method calls:
        boolean result = instance.contains(object);
        // Assertions:
        assertTrue(result);
    }

    @Test
    public void doesNotContainNonCOSObjectWhenObjectNotInPool() throws Exception {
        // Scenario: Verifies that the method returns false when the input is a COSBase (not a COSObject) and it is not present in the pool.
        // Covers branches: Branch 1 (false), Branch 3 (false)
        // Setup:
        COSObjectPool instance = new COSObjectPool(0L);
        COSBase object = new COSArray();
        // Method calls:
        boolean result = instance.contains(object);
        // Assertions:
        assertFalse(result);
    }
}