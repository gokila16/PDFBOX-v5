package org.apache.pdfbox.cos;

import java.util.Collection;
import java.util.HashSet;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class COSDictionary_getIndirectObjectKeys_Test {

    @Test
    public void happyPathTest() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSObjectKey expectedKey = new COSObjectKey(1, 0); // Corrected constructor usage
        dictionary.add(expectedKey);
        Collection<COSObjectKey> indirectObjects = new HashSet<>();
        dictionary.getIndirectObjectKeys(indirectObjects);
        Assertions.assertTrue(indirectObjects.contains(expectedKey));
    }

    @Test
    public void edgeCaseTest() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        Collection<COSObjectKey> indirectObjects = new HashSet<>();
        dictionary.getIndirectObjectKeys(indirectObjects);
        Assertions.assertTrue(indirectObjects.isEmpty());
    }

    @Test
    public void nullInputTest() throws Exception {
        COSDictionary dictionary = new COSDictionary(); // Added dictionary initialization
        Assertions.assertThrows(NullPointerException.class, () -> dictionary.getIndirectObjectKeys(null));
    }
}