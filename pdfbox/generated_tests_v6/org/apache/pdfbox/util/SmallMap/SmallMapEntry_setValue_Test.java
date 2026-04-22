package org.apache.pdfbox.util.SmallMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SmallMapEntry_setValue_Test {

    private SmallMapEntry<String, String> smallMapEntry;
    private String[] mapArr;
    private int keyIdx;

    @BeforeEach
    void setUp() {
        smallMapEntry = new SmallMapEntry<>();
        mapArr = new String[10]; // Assuming a size of 10 for the mapArr
        keyIdx = 0; // Set to a valid index for testing
        mapArr[keyIdx] = "oldValue"; // Initialize with a valid old value
    }

    @Test
    void setValueHappyPath() throws Exception {
        String value = "newValue";
        String oldValue = mapArr[keyIdx];
        String returnedValue = smallMapEntry.setValue(value);
        assertEquals(oldValue, returnedValue);
    }

    @Test
    void setValueNullValue() throws Exception {
        assertThrows(NullPointerException.class, () -> smallMapEntry.setValue((String) null));
    }

    @Test
    void setValueEdgeCase() throws Exception {
        String value = "edgeValue";
        keyIdx = mapArr.length - 1; // Set to the last valid index
        String oldValue = mapArr[keyIdx];
        String returnedValue = smallMapEntry.setValue(value);
        assertEquals(oldValue, returnedValue);
    }
}