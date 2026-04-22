package org.apache.pdfbox.pdmodel.interactive.form;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

import java.util.HashMap;
import java.util.Map;

// Mock classes to avoid compilation errors
class PDAnnotationWidget {
    public PDAppearanceDictionary getAppearance() {
        return null; // Placeholder implementation
    }
}

class PDAppearanceDictionary {
    public PDAppearanceEntry getNormalAppearance() {
        return null; // Placeholder implementation
    }
}

class PDAppearanceEntry {
    public Map<COSName, Object> getSubDictionary() {
        return null; // Placeholder implementation
    }
}

public class PDCheckBox_getOnValue_Test {

    @Mock
    private PDAnnotationWidget mockWidget;

    @Mock
    private PDAppearanceDictionary mockAppearanceDictionary;

    @Mock
    private PDAppearanceEntry mockNormalAppearance;

    private PDCheckBox pdCheckBox;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        
        // Create a mock PDAcroForm and a mock COSDictionary for the PDCheckBox constructor
        PDAcroForm mockAcroForm = mock(PDAcroForm.class);
        COSDictionary mockDictionary = mock(COSDictionary.class);
        
        // Initialize PDCheckBox with required parameters
        pdCheckBox = new PDCheckBox(mockAcroForm, mockDictionary, null);
        pdCheckBox.getWidgets().add(mockWidget);
    }

    @Test
    public void testGetOnValue_ReturnsCorrectOnValue() {
        // Arrange
        when(mockWidget.getAppearance()).thenReturn(mockAppearanceDictionary);
        when(mockAppearanceDictionary.getNormalAppearance()).thenReturn(mockNormalAppearance);

        Map<COSName, Object> appearanceEntries = new HashMap<>();
        appearanceEntries.put(COSName.getPDFName("Yes"), new Object()); // Simulating an On value
        appearanceEntries.put(COSName.Off, new Object()); // Simulating the Off value
        when(mockNormalAppearance.getSubDictionary()).thenReturn(appearanceEntries);

        // Act
        String onValue = pdCheckBox.getOnValue();

        // Assert
        assertEquals("Yes", onValue, "The On value should be 'Yes'");
    }

    @Test
    public void testGetOnValue_NoAppearanceDefinition_ReturnsEmptyString() {
        // Arrange
        when(mockWidget.getAppearance()).thenReturn(null);

        // Act
        String onValue = pdCheckBox.getOnValue();

        // Assert
        assertEquals("", onValue, "The On value should be an empty string when no appearance definition is present");
    }

    @Test
    public void testGetOnValue_NoNormalAppearance_ReturnsEmptyString() {
        // Arrange
        when(mockWidget.getAppearance()).thenReturn(mockAppearanceDictionary);
        when(mockAppearanceDictionary.getNormalAppearance()).thenReturn(null);

        // Act
        String onValue = pdCheckBox.getOnValue();

        // Assert
        assertEquals("", onValue, "The On value should be an empty string when no normal appearance is present");
    }

    @Test
    public void testGetOnValue_OnlyOffValuePresent_ReturnsEmptyString() {
        // Arrange
        when(mockWidget.getAppearance()).thenReturn(mockAppearanceDictionary);
        when(mockAppearanceDictionary.getNormalAppearance()).thenReturn(mockNormalAppearance);

        Map<COSName, Object> appearanceEntries = new HashMap<>();
        appearanceEntries.put(COSName.Off, new Object()); // Only Off value present
        when(mockNormalAppearance.getSubDictionary()).thenReturn(appearanceEntries);

        // Act
        String onValue = pdCheckBox.getOnValue();

        // Assert
        assertEquals("", onValue, "The On value should be an empty string when only the Off value is present");
    }
}