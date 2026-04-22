package org.apache.pdfbox.pdfparser;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.io.RandomAccessRead;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSParser_dereferenceCOSObject_Test {

    @Test
    public void happyPathTest() throws IOException {
        COSParser instance = new COSParser((RandomAccessRead) null);
        COSObject obj = new COSObject((COSObjectKey) null);
        COSBase parsedObj = instance.dereferenceCOSObject(obj);
        Assertions.assertNotNull(parsedObj);
    }

    @Test
    public void edgeCaseTest() throws Exception {
        COSParser instance = new COSParser((RandomAccessRead) null);
        COSObject obj = new COSObject((COSObjectKey) null);
        // TODO: Set the key of obj to null
        Assertions.assertThrows(NullPointerException.class, () -> instance.dereferenceCOSObject(obj));
    }

    @Test
    public void invalidInputTest() throws IOException {
        COSParser instance = new COSParser((RandomAccessRead) null);
        COSObject obj = new COSObject((COSObjectKey) null);
        COSBase parsedObj = instance.dereferenceCOSObject(obj);
        Assertions.assertNull(parsedObj);
    }
}