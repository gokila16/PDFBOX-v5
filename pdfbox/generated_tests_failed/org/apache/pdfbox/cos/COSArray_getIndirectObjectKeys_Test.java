package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;

public class COSArray_getIndirectObjectKeys_Test
{
    @Test
    public void testNullIndirectObjectsCollection() throws Exception
    {
        // Scenario: Verifies that the method handles a null `indirectObjects` collection gracefully without throwing an exception.
        // Covers branches: Branch 1 (true)
        // Setup:
        COSArray cosArray = new COSArray();
        // Method calls:
        // Assertions:
        Assertions.assertDoesNotThrow(() -> cosArray.getIndirectObjectKeys((Collection) null));
    }

    @Test
    public void testEmptyArrayNoIndirectObjects() throws Exception
    {
        // Scenario: Verifies that an empty `COSArray` with an empty `indirectObjects` collection results in no keys being added.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (loop does not execute)
        // Setup:
        COSArray cosArray = new COSArray();
        Collection<COSObjectKey> indirectObjects = new HashSet<>();
        // Method calls:
        cosArray.getIndirectObjectKeys(indirectObjects);
        // Assertions:
        Assertions.assertTrue(indirectObjects.isEmpty());
    }

    @Test
    public void testArrayWithNullElement() throws Exception
    {
        // Scenario: Verifies that a null element within the `COSArray` is skipped.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (loop executes), Branch 4 (true)
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add((COSBase) null);
        Collection<COSObjectKey> indirectObjects = new HashSet<>();
        // Method calls:
        cosArray.getIndirectObjectKeys(indirectObjects);
        // Assertions:
        Assertions.assertTrue(indirectObjects.isEmpty());
    }

    @Test
    public void testArrayWithDirectObjectNoKey() throws Exception
    {
        // Scenario: Verifies that direct objects (e.g., COSString, COSInteger) that do not have an associated `COSObjectKey` are ignored.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (loop executes), Branch 4 (false), Branch 5 (false), Branch 6 (false), Branch 7 (false), Branch 8 (false), Branch 9 (false)
        // Setup:
        COSArray cosArray = new COSArray();
        COSString directString = new COSString("Hello");
        COSInteger directInteger = COSInteger.get(123L); // Corrected: Use public static factory method
        cosArray.add(directString);
        cosArray.add(directInteger);
        Collection<COSObjectKey> indirectObjects = new HashSet<>();
        // Method calls:
        cosArray.getIndirectObjectKeys(indirectObjects);
        // Assertions:
        Assertions.assertTrue(indirectObjects.isEmpty());
    }

    @Test
    public void testArrayWithIndirectObjectAdded() throws Exception
    {
        // Scenario: Verifies that an indirect object (wrapped in `COSObject`) whose dereferenced value is not a dictionary or array has its key added.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (loop executes), Branch 4 (false), Branch 5 (false), Branch 6 (true), Branch 7 (false), Branch 8 (false), Branch 9 (true)
        // Setup:
        COSArray cosArray = new COSArray();
        COSObjectKey key1 = new COSObjectKey(1, 0);
        COSObject obj1 = new COSObject(new COSString("Value1"), key1);
        cosArray.add(obj1);
        Collection<COSObjectKey> indirectObjects = new HashSet<>();
        // Method calls:
        cosArray.getIndirectObjectKeys(indirectObjects);
        // Assertions:
        Assertions.assertEquals(1, indirectObjects.size());
        Assertions.assertTrue(indirectObjects.contains(key1));
    }

    @Test
    public void testArrayWithIndirectObjectAlreadyPresent() throws Exception
    {
        // Scenario: Verifies that an indirect object whose key is already present in the collection is skipped to prevent infinite recursion.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (loop executes), Branch 4 (false), Branch 5 (true)
        // Setup:
        COSArray cosArray = new COSArray();
        COSObjectKey key1 = new COSObjectKey(1, 0);
        COSObject obj1 = new COSObject(new COSString("Value1"), key1);
        cosArray.add(obj1);
        Collection<COSObjectKey> indirectObjects = new HashSet<>();
        indirectObjects.add(key1);
        // Method calls:
        cosArray.getIndirectObjectKeys(indirectObjects);
        // Assertions:
        Assertions.assertEquals(1, indirectObjects.size());
        Assertions.assertTrue(indirectObjects.contains(key1)); // No new keys should be added
    }

    @Test
    public void testArrayWithIndirectCOSDictionary() throws Exception
    {
        // Scenario: Verifies that an indirect dictionary (wrapped in `COSObject`) has its key added and its `getIndirectObjectKeys` method is recursively called.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (loop executes), Branch 4 (false), Branch 5 (false), Branch 6 (true), Branch 7 (true)
        // Setup:
        COSArray cosArray = new COSArray();
        COSObjectKey key1 = new COSObjectKey(1, 0);
        COSObjectKey key2 = new COSObjectKey(2, 0);
        COSDictionary innerDict = new COSDictionary();
        COSObject innerObj = new COSObject(new COSString("InnerValue"), key2);
        innerDict.setItem(COSName.getPDFName("Ref"), innerObj);
        COSObject obj1 = new COSObject(innerDict, key1);
        cosArray.add(obj1);
        Collection<COSObjectKey> indirectObjects = new HashSet<>();
        // Method calls:
        cosArray.getIndirectObjectKeys(indirectObjects);
        // Assertions:
        Assertions.assertEquals(2, indirectObjects.size());
        Assertions.assertTrue(indirectObjects.contains(key1));
        Assertions.assertTrue(indirectObjects.contains(key2));
    }

    @Test
    public void testArrayWithIndirectCOSArray() throws Exception
    {
        // Scenario: Verifies that an indirect array (wrapped in `COSObject`) has its key added and its `getIndirectObjectKeys` method is recursively called.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (loop executes), Branch 4 (false), Branch 5 (false), Branch 6 (true), Branch 7 (false), Branch 8 (true)
        // Setup:
        COSArray cosArray = new COSArray();
        COSObjectKey key1 = new COSObjectKey(1, 0);
        COSObjectKey key2 = new COSObjectKey(2, 0);
        COSArray innerArray = new COSArray();
        COSObject innerObj = new COSObject(new COSString("InnerValue"), key2);
        innerArray.add(innerObj);
        COSObject obj1 = new COSObject(innerArray, key1);
        cosArray.add(obj1);
        Collection<COSObjectKey> indirectObjects = new HashSet<>();
        // Method calls:
        cosArray.getIndirectObjectKeys(indirectObjects);
        // Assertions:
        Assertions.assertEquals(2, indirectObjects.size());
        Assertions.assertTrue(indirectObjects.contains(key1));
        Assertions.assertTrue(indirectObjects.contains(key2));
    }

    @Test
    public void testArrayWithDirectCOSDictionary() throws Exception
    {
        // Scenario: Verifies that a direct dictionary (not wrapped in `COSObject`) has its `getIndirectObjectKeys` method recursively called.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (loop executes), Branch 4 (false), Branch 5 (false), Branch 6 (false), Branch 7 (true)
        // Setup:
        COSArray cosArray = new COSArray();
        COSObjectKey key1 = new COSObjectKey(1, 0);
        COSDictionary innerDict = new COSDictionary();
        COSObject innerObj = new COSObject(new COSString("InnerValue"), key1);
        innerDict.setItem(COSName.getPDFName("Ref"), innerObj);
        cosArray.add(innerDict);
        Collection<COSObjectKey> indirectObjects = new HashSet<>();
        // Method calls:
        cosArray.getIndirectObjectKeys(indirectObjects);
        // Assertions:
        Assertions.assertEquals(1, indirectObjects.size());
        Assertions.assertTrue(indirectObjects.contains(key1));
    }

    @Test
    public void testArrayWithDirectCOSArray() throws Exception
    {
        // Scenario: Verifies that a direct array (not wrapped in `COSObject`) has its `getIndirectObjectKeys` method recursively called.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (loop executes), Branch 4 (false), Branch 5 (false), Branch 6 (false), Branch 7 (false), Branch 8 (true)
        // Setup:
        COSArray cosArray = new COSArray();
        COSObjectKey key1 = new COSObjectKey(1, 0);
        COSArray innerArray = new COSArray();
        COSObject innerObj = new COSObject(new COSString("InnerValue"), key1);
        innerArray.add(innerObj);
        cosArray.add(innerArray);
        Collection<COSObjectKey> indirectObjects = new HashSet<>();
        // Method calls:
        cosArray.getIndirectObjectKeys(indirectObjects);
        // Assertions:
        Assertions.assertEquals(1, indirectObjects.size());
        Assertions.assertTrue(indirectObjects.contains(key1));
    }

    @Test
    public void testComplexNestedStructureWithRecursionPrevention() throws Exception
    {
        // Scenario: Verifies that a complex, nested structure with circular references correctly collects all unique indirect object keys and prevents infinite recursion.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (loop executes), Branch 4 (false), Branch 5 (true), Branch 6 (true), Branch 7 (true), Branch 8 (true), Branch 9 (true)
        // Setup:
        COSArray outerArray = new COSArray();
        COSObjectKey key1 = new COSObjectKey(1, 0);
        COSObjectKey key2 = new COSObjectKey(2, 0);
        COSObjectKey key3 = new COSObjectKey(3, 0);

        COSDictionary dict1 = new COSDictionary();
        COSObject obj1 = new COSObject(dict1, key1);

        COSArray array2 = new COSArray();
        COSObject obj2 = new COSObject(array2, key2);

        COSObject obj3 = new COSObject(new COSString("FinalValue"), key3);

        dict1.setItem(COSName.getPDFName("ArrayRef"), obj2); // dict1 refers to obj2
        array2.add(obj3); // array2 refers to obj3
        array2.add(obj1); // array2 refers back to obj1 (circular reference)

        outerArray.add(obj1);
        Collection<COSObjectKey> indirectObjects = new HashSet<>();
        // Method calls:
        outerArray.getIndirectObjectKeys(indirectObjects);
        // Assertions:
        Assertions.assertEquals(3, indirectObjects.size());
        Assertions.assertTrue(indirectObjects.contains(key1));
        Assertions.assertTrue(indirectObjects.contains(key2));
        Assertions.assertTrue(indirectObjects.contains(key3));
    }
}