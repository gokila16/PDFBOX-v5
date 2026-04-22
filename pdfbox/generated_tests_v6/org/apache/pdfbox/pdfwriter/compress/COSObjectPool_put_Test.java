package org.apache.pdfbox.pdfwriter.compress;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdfwriter.compress.COSObjectPool;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSObjectPool_put_Test {

    @Test
    void happyPathPutTest() throws Exception {
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key = new COSObjectKey(0L, 0);
        COSBase object = new COSArray();
        COSObjectKey actualKey = instance.put(key, object);
        Assertions.assertNotNull(actualKey);
        Assertions.assertEquals(key, actualKey);
    }

    @Test
    void nullObjectTest() throws Exception {
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key = new COSObjectKey(0L, 0);
        COSBase object = null; // TODO: No construction provided for null object
        COSObjectKey actualKey = instance.put(key, object);
        Assertions.assertNull(actualKey);
    }

    @Test
    void existingObjectTest() throws Exception {
        COSObjectPool instance = new COSObjectPool(0L);
        COSObjectKey key = new COSObjectKey(0L, 0);
        COSBase object = new COSArray();
        instance.put(key, object); // Add the object first
        COSObjectKey actualKey = instance.put(key, object);
        Assertions.assertNull(actualKey);
    }
}