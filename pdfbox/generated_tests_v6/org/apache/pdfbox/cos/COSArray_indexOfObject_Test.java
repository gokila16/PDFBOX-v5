package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSArray_indexOfObject_Test {

    @Test
    void indexOfObjectHappyPath() throws Exception {
        COSObject existingObject = new COSObject(new COSBase() {}); // Provide a valid COSBase instance
        COSArray cosArray = new COSArray();
        cosArray.add(existingObject);
        int index = cosArray.indexOfObject(existingObject);
        Assertions.assertEquals(0, index);
    }

    @Test
    void indexOfObjectNotFound() throws Exception {
        COSObject nonExistentObject = new COSObject(new COSBase() {}); // Provide a valid COSBase instance
        COSArray cosArray = new COSArray();
        cosArray.add(new COSObject(new COSBase() {})); // Provide a valid COSBase instance
        int index = cosArray.indexOfObject(nonExistentObject);
        Assertions.assertEquals(-1, index);
    }

    @Test
    void indexOfObjectNullInput() throws Exception {
        COSArray cosArray = new COSArray();
        Assertions.assertThrows(NullPointerException.class, () -> cosArray.indexOfObject((COSBase) null));
    }
}