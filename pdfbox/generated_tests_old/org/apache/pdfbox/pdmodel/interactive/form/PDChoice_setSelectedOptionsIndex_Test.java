package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// Assuming PDChoiceField is a valid class in the package
class PDChoice_setSelectedOptionsIndex_Test {

    private PDChoiceField pdChoice; // Use a concrete subclass of PDChoice

    @BeforeEach
    void setUp() {
        pdChoice = new PDChoiceField(); // Instantiate the concrete subclass
        pdChoice.setMultiSelect(true); // Assume this method sets the multi-select capability
    }

    @Test
    void testSetSelectedOptionsIndex_ValidMultiSelect() {
        List<Integer> selectedIndices = Arrays.asList(0, 2);
        pdChoice.setSelectedOptionsIndex(selectedIndices);

        COSArray expectedArray = COSArray.ofCOSIntegers(selectedIndices);
        assertEquals(expectedArray, pdChoice.getCOSObject().getItem(COSName.I), 
                     "The selected options indices should match the expected values.");
    }

    @Test
    void testSetSelectedOptionsIndex_EmptyList() {
        pdChoice.setSelectedOptionsIndex(Collections.emptyList());

        assertNull(pdChoice.getCOSObject().getItem(COSName.I), 
                   "The selected options indices should be null when an empty list is provided.");
    }

    @Test
    void testSetSelectedOptionsIndex_NullList() {
        pdChoice.setSelectedOptionsIndex(null);

        assertNull(pdChoice.getCOSObject().getItem(COSName.I), 
                   "The selected options indices should be null when a null list is provided.");
    }

    @Test
    void testSetSelectedOptionsIndex_SingleSelectThrowsException() {
        pdChoice.setMultiSelect(false); // Set to single select

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pdChoice.setSelectedOptionsIndex(Arrays.asList(0));
        });

        assertEquals("Setting the indices is not allowed for choice fields not allowing multiple selections.", 
                     exception.getMessage());
    }
}