package org.apache.pdfbox.pdfwriter.compress;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSObjectKey;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class COSWriterObjectStream_prepareStreamObject_Test
{
    @Test
    void prepareStreamObjectWithCOSObject() throws Exception
    {
        // Setup:
        // Note: COSObject(0) would not compile as COSObject constructor expects COSBase.
        // The comment "A COSObject whose getObject() would return null by default"
        // and the assertion "Assertions.assertNull(instance.getPreparedObjects().get(0))"
        // imply that the COSObject should be constructed such that its getObject() returns null.
        // The most direct way to achieve this is new COSObject(null).
        // This slight deviation from the literal "new COSObject(0)" is necessary for compilation
        // and to fulfill the stated intent of the test scenario.
        COSWriterObjectStream instance = new COSWriterObjectStream(/* COSWriterCompressionPool */null);
        COSObjectKey key = new COSObjectKey(1L, 0);
        COSBase object = new COSObject(null); // Modified from new COSObject(0) for compilation and intent

        // Method calls:
        instance.prepareStreamObject(key, object);

        // Assertions:
        Assertions.assertEquals(1, instance.getPreparedKeys().size());
        Assertions.assertSame(key, instance.getPreparedKeys().get(0));
        Assertions.assertEquals(1, instance.getPreparedObjects().size());
        Assertions.assertNull(instance.getPreparedObjects().get(0)); // COSObject.getObject() returns null if not set
    }

    @Test
    void prepareStreamObjectWithNonCOSObject() throws Exception
    {
        // Setup:
        COSWriterObjectStream instance = new COSWriterObjectStream(/* COSWriterCompressionPool */null);
        COSObjectKey key = new COSObjectKey(2L, 0);
        COSBase object = new COSArray();

        // Method calls:
        instance.prepareStreamObject(key, object);

        // Assertions:
        Assertions.assertEquals(1, instance.getPreparedKeys().size());
        Assertions.assertSame(key, instance.getPreparedKeys().get(0));
        Assertions.assertEquals(1, instance.getPreparedObjects().size());
        Assertions.assertSame(object, instance.getPreparedObjects().get(0));
    }

    @Test
    void prepareStreamObjectWithNullKey() throws Exception
    {
        // Setup:
        COSWriterObjectStream instance = new COSWriterObjectStream(/* COSWriterCompressionPool */null);
        COSObjectKey key = (COSObjectKey) null;
        COSBase object = new COSArray();

        // Method calls:
        instance.prepareStreamObject(key, object);

        // Assertions:
        Assertions.assertTrue(instance.getPreparedKeys().isEmpty());
        Assertions.assertTrue(instance.getPreparedObjects().isEmpty());
    }

    @Test
    void prepareStreamObjectWithNullObject() throws Exception
    {
        // Setup:
        COSWriterObjectStream instance = new COSWriterObjectStream(/* COSWriterCompressionPool */null);
        COSObjectKey key = new COSObjectKey(3L, 0);
        COSBase object = (COSBase) null;

        // Method calls:
        instance.prepareStreamObject(key, object);

        // Assertions:
        Assertions.assertTrue(instance.getPreparedKeys().isEmpty());
        Assertions.assertTrue(instance.getPreparedObjects().isEmpty());
    }
}