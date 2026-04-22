package org.apache.pdfbox.pdfwriter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.pdfwriter.COSWriter;

public class COSWriter_doWriteObject_0_Test {

    @Test
    void doWriteObject_nullObject_returnsEarly() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = new COSWriter(outputStream);
        COSObjectKey key = new COSObjectKey(1L, 0);
        COSBase obj = (COSBase) null;

        writer.doWriteObject(key, obj);

        Assertions.assertEquals(0, outputStream.size());
    }

    @Test
    void doWriteObject_cosObjectWithNullInternalObject_returnsEarly() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = new COSWriter(outputStream);
        COSObjectKey key = new COSObjectKey(2L, 0);
        COSObject obj = new COSObject((COSBase) null);

        writer.doWriteObject(key, obj);

        Assertions.assertEquals(0, outputStream.size());
    }

    @Test
    void doWriteObject_cosInteger_writesObjectCorrectly() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = new COSWriter(outputStream);
        COSObjectKey key = new COSObjectKey(3L, 0);
        COSInteger obj = COSInteger.get(123L);
        String expectedOutput = "3 0 obj\n123\nendobj\n";

        writer.doWriteObject(key, obj);

        Assertions.assertEquals(expectedOutput, outputStream.toString(StandardCharsets.ISO_8859_1.name()));
    }

    @Test
    void doWriteObject_cosObjectWrappingCosInteger_writesObjectCorrectly() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        COSWriter writer = new COSWriter(outputStream);
        COSObjectKey key = new COSObjectKey(4L, 0);
        COSInteger internalObj = COSInteger.get(456L);
        COSObject obj = new COSObject(internalObj);
        String expectedOutput = "4 0 obj\n456\nendobj\n";

        writer.doWriteObject(key, obj);

        Assertions.assertEquals(expectedOutput, outputStream.toString(StandardCharsets.ISO_8859_1.name()));
    }
}