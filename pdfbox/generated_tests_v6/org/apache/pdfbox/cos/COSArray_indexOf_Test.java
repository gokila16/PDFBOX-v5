package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSArray_indexOf_Test {

    @Test
    void testIndexOfHappyPath() throws Exception {
        List<COSObjectable> list = new ArrayList<>();
        COSObjectable objectToAdd = new COSObjectable() {
            @Override
            public COSBase getCOSObject() {
                return null; // Implement as needed for the test
            }
        };
        list.add(objectToAdd);
        int index = list.indexOf(objectToAdd);
        Assertions.assertEquals(0, index);
    }

    @Test
    void testIndexOfNotFound() throws Exception {
        List<COSObjectable> list = new ArrayList<>();
        COSObjectable objectToAdd = new COSObjectable() {
            @Override
            public COSBase getCOSObject() {
                return null; // Implement as needed for the test
            }
        };
        list.add(objectToAdd);
        COSObjectable objectNotInList = new COSObjectable() {
            @Override
            public COSBase getCOSObject() {
                return null; // Implement as needed for the test
            }
        };
        int index = list.indexOf(objectNotInList);
        Assertions.assertEquals(-1, index);
    }

    @Test
    void testIndexOfNullObject() throws Exception {
        List<COSObjectable> list = new ArrayList<>();
        list.add(null);
        COSObjectable objectToSearch = null;
        int index = list.indexOf(objectToSearch);
        Assertions.assertEquals(0, index);
    }
}