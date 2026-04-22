package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDRadioButton_getSelectedExportValues_Test {

    private PDRadioButton radioButton;

    @BeforeEach
    void setUp() {
        // Create a PDDocument instance (can be empty for testing)
        PDDocument document = new PDDocument();
        // Create a COSDictionary instance
        COSDictionary cosDictionary = new COSDictionary();
        // Create a PDAcroForm instance with the document and dictionary
        PDAcroForm acroForm = new PDAcroForm(document, cosDictionary);
        // Initialize the radio button with the acroForm and dictionary
        radioButton = new PDRadioButton(acroForm, cosDictionary, null);
    }

    @Test
    void testGetSelectedExportValues_WithNoExportValues_ReturnsFieldValue() {
        // Arrange
        radioButton.setValue("selectedValue");
        // No export values set

        // Act
        List<String> result = radioButton.getSelectedExportValues();

        // Assert
        assertEquals(Collections.singletonList("selectedValue"), result, "Expected the result to contain the field value when no export values are set.");
    }

    @Test
    void testGetSelectedExportValues_WithMatchingExportValue_ReturnsExportValue() {
        // Arrange
        radioButton.setExportValues(Arrays.asList("exportValue1", "exportValue2", "exportValue3"));
        // Assuming there's a way to set the corresponding values
        radioButton.setValue("exportValue2"); // This should match with the export value

        // Act
        List<String> result = radioButton.getSelectedExportValues();

        // Assert
        assertEquals(Collections.singletonList("exportValue2"), result, "Expected the result to contain the corresponding export value for the selected value.");
    }

    @Test
    void testGetSelectedExportValues_WithNoMatchingExportValue_ReturnsFieldValue() {
        // Arrange
        radioButton.setExportValues(Arrays.asList("exportValue1", "exportValue2"));
        radioButton.setValue("selectedValue");

        // Act
        List<String> result = radioButton.getSelectedExportValues();

        // Assert
        assertEquals(Collections.singletonList("selectedValue"), result, "Expected the result to contain the field value when there is no matching export value.");
    }
}