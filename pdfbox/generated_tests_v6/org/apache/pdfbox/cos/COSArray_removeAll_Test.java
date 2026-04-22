package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSArray_removeAll_Test {

    private final COSArray collection = new COSArray();

    @Test
    public void removeAllHappyPath() throws IOException {
        List<COSObjectable> objectsList = new ArrayList<>();
        COSObjectable object1 = new COSObjectable() {}; // Construct a valid COSObjectable object
        COSObjectable object2 = new COSObjectable() {}; // Construct a valid COSObjectable object
        objectsList.add(object1);
        objectsList.add(object2);
        collection.add(object1);
        collection.add(object2);
        collection.removeAll(objectsList);
        collection.getUpdateState().update();
        Assertions.assertFalse(collection.contains(object1));
        Assertions.assertFalse(collection.contains(object2));
    }

    @Test
    public void removeAllEmptyCollection() throws IOException {
        List<COSObjectable> objectsList = new ArrayList<>();
        COSObjectable object1 = new COSObjectable() {}; // Construct a valid COSObjectable object
        collection.add(object1);
        collection.removeAll(objectsList);
        collection.getUpdateState().update();
        Assertions.assertTrue(collection.contains(object1));
    }

    @Test
    public void removeAllNullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> collection.removeAll(null));
    }
}