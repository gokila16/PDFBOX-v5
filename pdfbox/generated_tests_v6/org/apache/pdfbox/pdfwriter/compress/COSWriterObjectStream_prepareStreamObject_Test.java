package org.apache.pdfbox.pdfwriter.compress;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.pdfwriter.COSWriter; // Corrected import
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSWriterObjectStream_prepareStreamObject_Test {

    @Test
    void prepareStreamObject_happyPath() throws Exception {
        COSWriter instance = new COSWriter(/* COSWriterCompressionPool */ null); // Changed to COSWriter
        COSObjectKey key = new COSObjectKey(0L, 0);
        COSBase object = new COSArray();
        instance.prepareStreamObject(key, object);
        Assertions.assertTrue(instance.preparedKeys.contains(key));
        Assertions.assertTrue(instance.preparedObjects.contains(object));
    }

    @Test
    void prepareStreamObject_nullKey() throws Exception {
        COSWriter instance = new COSWriter(/* COSWriterCompressionPool */ null); // Changed to COSWriter
        COSBase object = new COSArray();
        instance.prepareStreamObject((COSObjectKey) null, object); // Cast null to COSObjectKey
        Assertions.assertTrue(instance.preparedKeys.isEmpty());
        Assertions.assertTrue(instance.preparedObjects.isEmpty());
    }

    @Test
    void prepareStreamObject_nullObject() throws Exception {
        COSWriter instance = new COSWriter(/* COSWriterCompressionPool */ null); // Changed to COSWriter
        COSObjectKey key = new COSObjectKey(0L, 0);
        instance.prepareStreamObject(key, (COSBase) null); // Cast null to COSBase
        Assertions.assertTrue(instance.preparedKeys.isEmpty());
        Assertions.assertTrue(instance.preparedObjects.isEmpty());
    }
}