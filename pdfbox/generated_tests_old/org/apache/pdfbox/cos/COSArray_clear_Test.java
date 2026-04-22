package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class COSArray {
    private List<Object> objects;
    private UpdateState updateState;

    public COSArray() {
        this.objects = new ArrayList<>();
        this.updateState = new UpdateState();
    }

    public void addObject(Object obj) {
        objects.add(obj);
    }

    public void clear() {
        objects.clear();
        updateState.update();
    }

    public List<Object> getObjects() {
        return objects;
    }

    public UpdateState getUpdateState() {
        return updateState;
    }

    public static class UpdateState {
        private boolean updated;

        public void update() {
            updated = true;
        }

        public boolean isUpdated() {
            return updated;
        }
    }
}

public class COSArray_clear_Test {

    private COSArray cosArray;

    @BeforeEach
    public void setUp() {
        cosArray = new COSArray();
        cosArray.addObject(new Object());
        cosArray.addObject(new Object());
    }

    @Test
    public void testClearRemovesAllObjectsAndUpdatesState() {
        // Verify that the collection has objects before clearing
        assertTrue(cosArray.getObjects().size() > 0, "The collection should have objects before clearing.");

        // Call the clear method
        cosArray.clear();

        // Verify that the collection is empty after clearing
        assertTrue(cosArray.getObjects().isEmpty(), "The collection should be empty after clearing.");

        // Verify that the update state has been updated
        assertTrue(cosArray.getUpdateState().isUpdated(), "The update state should be marked as updated after clearing.");
    }
}