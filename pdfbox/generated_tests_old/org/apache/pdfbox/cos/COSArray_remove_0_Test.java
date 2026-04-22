package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class COSArray {
    private List<COSBase> objects;

    public COSArray() {
        this.objects = new ArrayList<>();
    }

    public void add(COSBase object) {
        objects.add(object);
    }

    public COSBase remove(int i) {
        if (i < 0 || i >= objects.size()) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + objects.size());
        }
        return objects.remove(i);
    }
}

class COSBase {
    private String value;

    public COSBase(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}

public class COSArray_remove_0_Test {

    private COSArray cosArray;

    @BeforeEach
    public void setUp() {
        cosArray = new COSArray();
        cosArray.add(new COSBase("First"));
        cosArray.add(new COSBase("Second"));
        cosArray.add(new COSBase("Third"));
    }

    @Test
    public void testRemoveElementAtValidIndex() {
        // Arrange
        int indexToRemove = 1; // Removing "Second"
        
        // Act
        COSBase removedElement = cosArray.remove(indexToRemove);
        
        // Assert
        assertEquals("Second", removedElement.getValue(), "The removed element should be 'Second'");
    }

    @Test
    public void testRemoveElementAtInvalidIndex() {
        // Arrange
        int invalidIndex = 5; // Out of bounds index
        
        // Act & Assert
        assertThrows(IndexOutOfBoundsException.class, () -> {
            cosArray.remove(invalidIndex);
        }, "Removing an element at an invalid index should throw IndexOutOfBoundsException");
    }

    @Test
    public void testRemoveElementAtZeroIndex() {
        // Arrange
        int indexToRemove = 0; // Removing "First"
        
        // Act
        COSBase removedElement = cosArray.remove(indexToRemove);
        
        // Assert
        assertEquals("First", removedElement.getValue(), "The removed element should be 'First'");
    }
}