package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class COSArray {
    private java.util.List<COSBase> objects = new java.util.ArrayList<>();

    public boolean remove(COSBase o) {
        boolean removed = objects.remove(o);
        if (removed) {
            getUpdateState().update();
        }
        return removed;
    }

    public void add(COSBase o) {
        objects.add(o);
    }

    public UpdateState getUpdateState() {
        return new UpdateState();
    }

    class UpdateState {
        public void update() {
            // Update logic here
        }
    }
}

class COSBase {
    private final String name;

    public COSBase(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof COSBase)) return false;
        COSBase other = (COSBase) obj;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}

public class COSArray_remove_1_Test {

    private COSArray cosArray;
    private COSBase testObject;

    @BeforeEach
    public void setUp() {
        cosArray = new COSArray();
        testObject = new COSBase("TestObject");
        cosArray.add(testObject);
    }

    @Test
    public void testRemoveExistingObject() {
        // Act
        boolean isRemoved = cosArray.remove(testObject);

        // Assert
        assertTrue(isRemoved, "The object should have been removed successfully.");
    }

    @Test
    public void testRemoveNonExistingObject() {
        // Arrange
        COSBase nonExistentObject = new COSBase("NonExistentObject");

        // Act
        boolean isRemoved = cosArray.remove(nonExistentObject);

        // Assert
        assertFalse(isRemoved, "Removing a non-existent object should return false.");
    }
}