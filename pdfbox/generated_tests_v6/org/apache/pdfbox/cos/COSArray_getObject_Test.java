package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSArray_getObject_Test {

    private List<COSObjectable> objects;

    public COSArray_getObject_Test() {
        objects = new ArrayList<>();
    }

    public COSBase getObject(int index) {
        COSObjectable obj = objects.get(index);
        if (obj instanceof COSObject) {
            obj = ((COSObject) obj).getObject();
        }
        if (obj instanceof COSNull) {
            obj = null;
        }
        return obj;
    }

    @Test
    void happyPathTest() throws Exception {
        COSObject expectedObject = new COSObject(new COSBase() {}); // Assume this is a valid COSObject
        objects.add(expectedObject);
        objects.add((COSObjectable) null);
        int index = 0;
        COSBase result = getObject(index);
        Assertions.assertEquals(expectedObject, result);
    }

    @Test
    void edgeCaseTest() throws Exception {
        objects.add((COSObjectable) null);
        int index = 0;
        COSBase result = getObject(index);
        Assertions.assertNull(result);
    }

    @Test
    void indexOutOfBoundsTest() throws Exception {
        objects.add(new COSObject(new COSBase() {}));
        int invalidIndex = 1;
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> getObject(invalidIndex));
    }
}