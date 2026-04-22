package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.Arrays;
import java.util.Collections;

public class COSDictionary_getIndirectObjectKeys_Test {

    private COSDictionary dictionary;
    private Set<COSObjectKey> indirectObjects;

    @BeforeEach
    void setUp() {
        dictionary = new COSDictionary();
        indirectObjects = new HashSet<>();
    }

    // Helper to create an indirect COSDictionary
    private COSDictionary createIndirectDictionary(int objNum, int genNum) {
        COSDictionary dict = new COSDictionary();
        COSObjectKey key = new COSObjectKey(objNum, genNum);
        // Creating a COSObject sets the key on the wrapped COSBase
        new COSObject(dict, key); 
        return dict;
    }

    // Helper to create an indirect COSArray
    private COSArray createIndirectArray(int objNum, int genNum) {
        COSArray array = new COSArray();
        COSObjectKey key = new COSObjectKey(objNum, genNum);
        // Creating a COSObject sets the key on the wrapped COSBase
        new COSObject(array, key); 
        return array;
    }

    @Test
    void testGetIndirectObjectKeys_emptyDictionary() throws Exception {
        dictionary.getIndirectObjectKeys(indirectObjects);
        assertTrue(indirectObjects.isEmpty());
    }
}