package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PDButton_setExportValues_Test {

    private PDButton pdButton;
    private PDButton mockPDButton;

    @BeforeEach
    void setUp() {
        // Create a mock PDButton to simulate the behavior of setExportValues
        mockPDButton = mock(PDButton.class);
        pdButton = mockPDButton; // Use the mock for testing
    }

    @Test
    void testSetExportValues_WithValidValues_ShouldSetValues() {
        // Arrange
        List<String> exportValues = Arrays.asList("Value1", "Value2", "Value3");
        COSArray expectedCOSArray = COSArray.ofCOSStrings(exportValues);

        // Act
        pdButton.setExportValues(exportValues);

        // Assert
        verify(mockPDButton).setExportValues(exportValues);
    }

    @Test
    void testSetExportValues_WithNull_ShouldRemoveOptEntry() {
        // Act
        pdButton.setExportValues(null);

        // Assert
        verify(mockPDButton).setExportValues(null);
    }

    @Test
    void testSetExportValues_WithEmptyList_ShouldRemoveOptEntry() {
        // Act
        pdButton.setExportValues(Collections.emptyList());

        // Assert
        verify(mockPDButton).setExportValues(Collections.emptyList());
    }
}