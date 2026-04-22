package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.Collection;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSArray_getIndirectObjectKeys_Test {

    @Test
    public void happyPathTest() throws Exception {
        COSArray cosArray = new COSArray();
        COSDictionary cosDictionary = new COSDictionary();
        COSObjectKey cosObjectKey = new COSObjectKey(0, 0); // Create a COSObjectKey instance with valid parameters
        COSObject cosObject = new COSObject(cosDictionary, cosObjectKey); // Use the correct constructor
        cosArray.add(cosDictionary);
        cosArray.add(cosObject);
        
        Collection<COSObjectKey> indirectObjects = new ArrayList<>();
        cosArray.getIndirectObjectKeys(indirectObjects);
        
        Assertions.assertTrue(indirectObjects.contains(cosDictionary.getKeyForValue(cosDictionary)));
        Assertions.assertTrue(indirectObjects.contains(cosObject.getObject()));
    }

    @Test
    public void nullIndirectObjectsTest() throws Exception {
        COSArray cosArray = new COSArray();
        COSDictionary cosDictionary = new COSDictionary();
        COSObjectKey cosObjectKey = new COSObjectKey(0, 0); // Create a COSObjectKey instance with valid parameters
        COSObject cosObject = new COSObject(cosDictionary, cosObjectKey); // Use the correct constructor
        cosArray.add(cosDictionary);
        cosArray.add(cosObject);
        
        Assertions.assertDoesNotThrow(() -> cosArray.getIndirectObjectKeys((Collection<COSObjectKey>) null));
    }

    @Test
    public void endlessRecursionPreventionTest() throws Exception {
        COSArray cosArray = new COSArray();
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.getPDFName("self"), cosDictionary); // Self-reference to prevent endless recursion
        cosArray.add(cosDictionary);
        
        Collection<COSObjectKey> indirectObjects = new ArrayList<>();
        
        cosArray.getIndirectObjectKeys(indirectObjects);
        
        Assertions.assertEquals(1, indirectObjects.size()); // Only the initial key should be added.
    }
}