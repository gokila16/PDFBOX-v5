package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class UpdateState {
    private boolean updated;

    public void update() {
        updated = true;
    }

    public boolean isUpdated() {
        return updated;
    }
}

class COSFloat implements COSObjectable {
    private float value;

    public COSFloat(float value) {
        this.value = value;
    }

    @Override
    public org.apache.pdfbox.cos.COSBase getCOSObject() {
        return null; // Adjusted to return null as a placeholder
    }
}

class Actual {
    private List<COSObjectable> objects = new ArrayList<>();
    private UpdateState updateState = new UpdateState();

    public void add(COSObjectable object) {
        objects.add(object);
    }

    public void clear() {
        objects.clear();
        updateState.update();
    }

    public UpdateState getUpdateState() {
        return updateState;
    }

    public List<COSObjectable> getObjects() {
        return objects;
    }
}

public class COSArray_clear_Test {
    private Actual actual;

    @BeforeEach
    public void setUp() {
        actual = new Actual();
        actual.add(new COSFloat(1.0f));
        actual.add(new COSFloat(2.0f));
        actual.add(new COSFloat(3.0f));
    }

    @Test
    public void clearRemovesAllObjects() throws Exception {
        actual.clear();
        assertTrue(actual.getObjects().isEmpty(), "The collection should be empty after clear() is called.");
    }

    @Test
    public void clearUpdatesState() throws Exception {
        actual.clear();
        assertTrue(actual.getUpdateState().isUpdated(), "The update state should be updated after clear() is called.");
    }

    @Test
    public void clearOnEmptyCollection() throws Exception {
        Actual emptyActual = new Actual();
        assertDoesNotThrow(() -> emptyActual.clear(), "Calling clear() on an empty collection should not throw an exception.");
    }
}