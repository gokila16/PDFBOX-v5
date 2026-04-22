package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PDChoice_setValue_1_Test {

    private PDChoice pdChoice;

    @BeforeEach
    void setUp() {
        // Create a mock PDAcroForm, COSDictionary, and PDNonTerminalField
        PDAcroForm acroForm = new PDAcroForm(null); // Pass null or a mock as needed
        COSDictionary cosDictionary = new COSDictionary();
        PDNonTerminalField nonTerminalField = new PDNonTerminalField(acroForm, cosDictionary); // Adjust as necessary

        // Initialize PDChoice with the required parameters
        pdChoice = new PDChoice(acroForm, cosDictionary, nonTerminalField);
        pdChoice.setMultiSelect(true); // Assuming there's a method to set this
        pdChoice.setOptions(Arrays.asList("Option1", "Option2", "Option3")); // Mock options
    }

    @Test
    void testSetValue_ValidMultiSelectValues() throws IOException {
        List<String> selectedValues = Arrays.asList("Option1", "Option2");
        
        pdChoice.setValue(selectedValues);
        
        // Verify that the values are set correctly
        COSArray expectedValues = COSArray.ofCOSStrings(selectedValues);
        assertEquals(expectedValues, pdChoice.getCOSObject().getItem(COSName.V));
    }

    @Test
    void testSetValue_EmptyValues() throws IOException {
        pdChoice.setValue(Collections.emptyList());
        
        // Verify that the items are removed when an empty list is provided
        assertNull(pdChoice.getCOSObject().getItem(COSName.V));
        assertNull(pdChoice.getCOSObject().getItem(COSName.I));
    }

    @Test
    void testSetValue_InvalidValues_ThrowsException() {
        List<String> invalidValues = Arrays.asList("InvalidOption");
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pdChoice.setValue(invalidValues);
        });
        
        assertEquals("The values are not contained in the selectable options.", exception.getMessage());
    }

    @Test
    void testSetValue_NonMultiSelect_ThrowsException() {
        pdChoice.setMultiSelect(false); // Set to non-multi-select
        
        List<String> selectedValues = Arrays.asList("Option1");
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pdChoice.setValue(selectedValues);
        });
        
        assertEquals("The list box does not allow multiple selections.", exception.getMessage());
    }
}