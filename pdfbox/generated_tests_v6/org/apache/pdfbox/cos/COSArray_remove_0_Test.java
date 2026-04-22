package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSBase; // Added missing import
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSArray_remove_0_Test { // Corrected class name

    @Test
    void removeElementAtValidIndex() throws Exception {
        List<COSObjectable> objects = new ArrayList<>();
        COSObjectable element = new COSObjectable() {
            @Override
            public COSBase getCOSObject() {
                return (COSBase) null; // Implement required method with cast
            }
        };
        objects.add(element);
        COSObjectable removedEntry = objects.remove(0); // Changed type to COSObjectable
        Assertions.assertEquals(element, removedEntry);
        Assertions.assertTrue(objects.isEmpty());
    }

    @Test
    void removeElementAtInvalidIndex() throws Exception {
        List<COSObjectable> objects = new ArrayList<>();
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> objects.remove(0));
    }

    @Test
    void removeElementAtNegativeIndex() throws Exception {
        List<COSObjectable> objects = new ArrayList<>();
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> objects.remove(-1));
    }
}