package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget; // Ensure this import is correct
import org.apache.pdfbox.pdmodel.common.COSName; // Use COSName instead of PDName
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDRadioButton_getSelectedIndex_Test {

    @Test
    void testGetSelectedIndex_ReturnsFirstSelectedIndex_WhenOneOptionIsSelected() {
        // Arrange
        PDAnnotationWidget selectedWidget = Mockito.mock(PDAnnotationWidget.class);
        Mockito.when(selectedWidget.getAppearanceState()).thenReturn(COSName.getPDFName("On")); // Use COSName

        PDAnnotationWidget unselectedWidget1 = Mockito.mock(PDAnnotationWidget.class);
        Mockito.when(unselectedWidget1.getAppearanceState()).thenReturn(COSName.getPDFName("Off"));

        PDAnnotationWidget unselectedWidget2 = Mockito.mock(PDAnnotationWidget.class);
        Mockito.when(unselectedWidget2.getAppearanceState()).thenReturn(COSName.getPDFName("Off"));

        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(unselectedWidget1);
        widgets.add(selectedWidget);
        widgets.add(unselectedWidget2);

        PDRadioButton radioButton = Mockito.mock(PDRadioButton.class);
        Mockito.when(radioButton.getWidgets()).thenReturn(widgets);

        // Act
        int selectedIndex = radioButton.getSelectedIndex();

        // Assert
        assertEquals(1, selectedIndex, "The selected index should be 1 for the first selected option.");
    }

    @Test
    void testGetSelectedIndex_ReturnsNegativeOne_WhenNoOptionsAreSelected() {
        // Arrange
        PDAnnotationWidget unselectedWidget1 = Mockito.mock(PDAnnotationWidget.class);
        Mockito.when(unselectedWidget1.getAppearanceState()).thenReturn(COSName.getPDFName("Off"));

        PDAnnotationWidget unselectedWidget2 = Mockito.mock(PDAnnotationWidget.class);
        Mockito.when(unselectedWidget2.getAppearanceState()).thenReturn(COSName.getPDFName("Off"));

        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(unselectedWidget1);
        widgets.add(unselectedWidget2);

        PDRadioButton radioButton = Mockito.mock(PDRadioButton.class);
        Mockito.when(radioButton.getWidgets()).thenReturn(widgets);

        // Act
        int selectedIndex = radioButton.getSelectedIndex();

        // Assert
        assertEquals(-1, selectedIndex, "The selected index should be -1 when no options are selected.");
    }

    @Test
    void testGetSelectedIndex_ReturnsFirstSelectedIndex_WhenMultipleOptionsExist() {
        // Arrange
        PDAnnotationWidget selectedWidget = Mockito.mock(PDAnnotationWidget.class);
        Mockito.when(selectedWidget.getAppearanceState()).thenReturn(COSName.getPDFName("On"));

        PDAnnotationWidget unselectedWidget1 = Mockito.mock(PDAnnotationWidget.class);
        Mockito.when(unselectedWidget1.getAppearanceState()).thenReturn(COSName.getPDFName("Off"));

        PDAnnotationWidget unselectedWidget2 = Mockito.mock(PDAnnotationWidget.class);
        Mockito.when(unselectedWidget2.getAppearanceState()).thenReturn(COSName.getPDFName("Off"));

        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(unselectedWidget1);
        widgets.add(selectedWidget);
        widgets.add(unselectedWidget2);

        PDRadioButton radioButton = Mockito.mock(PDRadioButton.class);
        Mockito.when(radioButton.getWidgets()).thenReturn(widgets);

        // Act
        int selectedIndex = radioButton.getSelectedIndex();

        // Assert
        assertEquals(1, selectedIndex, "The selected index should be 1 for the first selected option.");
    }
}