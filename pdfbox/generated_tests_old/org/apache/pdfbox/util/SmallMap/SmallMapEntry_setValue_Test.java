package org.apache.pdfbox.util.SmallMap;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SmallMapEntry_setValue_Test {

    private SmallMapEntry<String, String> smallMapEntry;

    @BeforeEach
    void setUp() {
        // Assuming SmallMapEntry has a constructor that initializes the key and value
        smallMapEntry = new SmallMapEntry<>("key1", "value1");
    }

    @Test
    void testSetValue_ValidValue_ReturnsOldValue() {
        // Arrange
        String newValue = "value2";

        // Act
        String oldValue = smallMapEntry.setValue(newValue);

        // Assert
        assertEquals("value1", oldValue, "The old value should be 'value1'");
        assertEquals("value2", smallMapEntry.getValue(), "The new value should be set to 'value2'");
    }

    @Test
    void testSetValue_NullValue_ThrowsNullPointerException() {
        // Act & Assert
        NullPointerException exception = assertThrows(NullPointerException.class, () -> {
            smallMapEntry.setValue(null);
        });

        // Assert
        assertEquals("Key or value must not be null.", exception.getMessage());
    }
}