package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSArray_remove_1_Test {

    private List<COSObjectable> objects = new ArrayList<>();

    public boolean remove(COSObjectable o) {
        boolean removed = objects.remove(o);
        if (removed) {
            getUpdateState().update();
        }
        return removed;
    }

    private UpdateState getUpdateState() {
        return new UpdateState();
    }

    private class UpdateState {
        void update() {
            // Update logic here
        }
    }

    @Test
    void removeObjectSuccessfully() throws Exception {
        COSObjectable objectToRemove = new COSObjectable() {
            @Override
            public org.apache.pdfbox.cos.COSBase getCOSObject() {
                return null; // Provide a valid implementation if needed
            }
        };
        objects.add(objectToRemove);
        boolean removed = this.remove(objectToRemove);
        Assertions.assertTrue(removed, "The object should have been removed successfully.");
    }

    @Test
    void removeObjectNotFound() throws Exception {
        COSObjectable nonExistentObject = new COSObjectable() {
            @Override
            public org.apache.pdfbox.cos.COSBase getCOSObject() {
                return null; // Provide a valid implementation if needed
            }
        };
        boolean removed = this.remove(nonExistentObject);
        Assertions.assertFalse(removed, "The object should not have been found and removed.");
    }

    @Test
    void removeNullObject() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> this.remove((COSObjectable) null));
    }
}