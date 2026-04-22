package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

class FDFField_getOptions_Test {

    private FDFField fdfField;

    @BeforeEach
    void setUp() {
        // Create a mock FDFField with a COSArray containing options
        fdfField = new FDFField();
        // Create a COSArray and add options
        COSArray optionsArray = new COSArray();
        optionsArray.add(new COSString("Option 1"));
        optionsArray.add(new COSString("Option 2"));
        optionsArray.add(new COSString("Option 3"));
        
        // Set the options in the FDFField (assuming a method exists)
        fdfField.setOptions(optionsArray); // Hypothetical method
    }

    @Test
    void testGetOptionsReturnsCorrectListOfStrings() {
        // Act
        List<Object> options = fdfField.getOptions();

        // Convert COSArray to List<Object>
        List<Object> optionsList = new ArrayList<>();
        for (int i = 0; i < options.size(); i++) {
            optionsList.add(options.get(i));
        }

        // Assert
        assertNotNull(optionsList, "The options list should not be null.");
        assertEquals(3, optionsList.size(), "The options list should contain 3 elements.");
        assertEquals("Option 1", optionsList.get(0).toString(), "The first option should be 'Option 1'.");
        assertEquals("Option 2", optionsList.get(1).toString(), "The second option should be 'Option 2'.");
        assertEquals("Option 3", optionsList.get(2).toString(), "The third option should be 'Option 3'.");
    }

    @Test
    void testGetOptionsReturnsNullWhenNoOptions() {
        // Arrange
        fdfField.setOptions(null); // Hypothetical method to clear options

        // Act
        List<Object> options = fdfField.getOptions();

        // Assert
        assertEquals(null, options, "The options list should be null when no options are set.");
    }
}