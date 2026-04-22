package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSArray_retainAll_Test {

    @Test
    void retainAll_happyPath() throws Exception {
        List<COSObjectable> initialList = new ArrayList<>(); // TODO: Populate with valid COSObjectable objects
        List<COSObjectable> objectsToRetain = new ArrayList<>(); // TODO: Populate with valid COSObjectable objects that are a subset of initialList
        initialList.retainAll(objectsToRetain);
        Assertions.assertTrue(initialList.containsAll(objectsToRetain));
        Assertions.assertEquals(objectsToRetain.size(), initialList.size());
    }

    @Test
    void retainAll_emptyCollection() throws Exception {
        List<COSObjectable> initialList = new ArrayList<>(); // Empty list
        List<COSObjectable> objectsToRetain = new ArrayList<>(); // TODO: Populate with valid COSObjectable objects
        initialList.retainAll(objectsToRetain);
        Assertions.assertTrue(initialList.isEmpty());
    }

    @Test
    void retainAll_nullInput() throws Exception {
        List<COSObjectable> initialList = new ArrayList<>(); // TODO: Populate with valid COSObjectable objects
        Assertions.assertThrows(NullPointerException.class, () -> initialList.retainAll(null));
    }
}