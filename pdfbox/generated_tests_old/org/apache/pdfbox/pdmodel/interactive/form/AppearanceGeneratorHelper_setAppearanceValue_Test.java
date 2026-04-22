package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class AppearanceGeneratorHelper_setAppearanceValue_Test {

    private AppearanceGeneratorHelper appearanceGeneratorHelper;
    private PDField mockField;
    private PDAnnotationWidget mockWidget;
    private PDAppearanceDictionary mockAppearanceDictionary;

    @BeforeEach
    void setUp() {
        // Mocking the necessary classes
        mockField = mock(PDVariableText.class);
        mockWidget = mock(PDAnnotationWidget.class);
        mockAppearanceDictionary = mock(PDAppearanceDictionary.class);
        
        appearanceGeneratorHelper = new AppearanceGeneratorHelper((PDVariableText) mockField);
        
        // Set up the mock field and widget
        when(mockField.getWidgets()).thenReturn(Collections.singletonList(mockWidget));
        when(mockWidget.getAppearance()).thenReturn(mockAppearanceDictionary);
        when(mockAppearanceDictionary.getNormalAppearance()).thenReturn(null);
    }

    @Test
    void testSetAppearanceValue_SingleLineTextField() throws IOException {
        String inputValue = "Hello World";
        appearanceGeneratorHelper.setAppearanceValue(inputValue);

        // Verify that the appearance stream was set correctly
        verify(mockWidget, times(1)).setAppearance(any(PDAppearanceDictionary.class));
        // Assuming getValue() returns the last set value
        assertEquals("Hello World", appearanceGeneratorHelper.getValue());
    }

    @Test
    void testSetAppearanceValue_EmptyValue() throws IOException {
        String inputValue = "";
        appearanceGeneratorHelper.setAppearanceValue(inputValue);

        // Verify that the appearance stream was set correctly
        verify(mockWidget, times(1)).setAppearance(any(PDAppearanceDictionary.class));
        assertEquals("", appearanceGeneratorHelper.getValue());
    }

    @Test
    void testSetAppearanceValue_NullValue() {
        String inputValue = null;

        // Expecting an IOException when passing null
        assertThrows(IOException.class, () -> {
            appearanceGeneratorHelper.setAppearanceValue(inputValue);
        });
    }
}