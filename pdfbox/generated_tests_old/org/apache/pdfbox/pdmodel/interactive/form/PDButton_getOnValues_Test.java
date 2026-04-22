package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class PDButton_getOnValues_Test {

    private PDButton pdButton;

    @BeforeEach
    void setUp() {
        pdButton = Mockito.mock(PDButton.class);
    }

    @Test
    void testGetOnValues_WithExportValues() {
        // Arrange
        List<String> exportValues = Arrays.asList("Value1", "Value2");
        when(pdButton.getExportValues()).thenReturn(exportValues);
        
        // Act
        Set<String> onValues = pdButton.getOnValues();
        
        // Assert
        Set<String> expectedOnValues = new HashSet<>(exportValues);
        assertEquals(expectedOnValues, onValues, "The on values should match the export values when they are present.");
    }

    @Test
    void testGetOnValues_WithWidgets() {
        // Arrange
        // Since PDAnnotationWidget is not recognized, we will mock it as an Object
        Object widget1 = Mockito.mock(Object.class);
        Object widget2 = Mockito.mock(Object.class);
        
        // Assuming the getOnValue method returns a String, we will mock it accordingly
        when(widget1.toString()).thenReturn("WidgetValue1");
        when(widget2.toString()).thenReturn("WidgetValue2");
        
        when(pdButton.getWidgets()).thenReturn(Arrays.asList(widget1, widget2));
        when(pdButton.getExportValues()).thenReturn(Arrays.asList()); // No export values
        
        // Act
        Set<String> onValues = pdButton.getOnValues();
        
        // Assert
        Set<String> expectedOnValues = new HashSet<>(Arrays.asList("WidgetValue1", "WidgetValue2"));
        assertEquals(expectedOnValues, onValues, "The on values should match the values from the widgets when no export values are present.");
    }

    @Test
    void testGetOnValues_NoValues() {
        // Arrange
        when(pdButton.getExportValues()).thenReturn(Arrays.asList()); // No export values
        when(pdButton.getWidgets()).thenReturn(Arrays.asList()); // No widgets
        
        // Act
        Set<String> onValues = pdButton.getOnValues();
        
        // Assert
        assertEquals(new HashSet<>(), onValues, "The on values should be empty when there are no export values and no widgets.");
    }
}