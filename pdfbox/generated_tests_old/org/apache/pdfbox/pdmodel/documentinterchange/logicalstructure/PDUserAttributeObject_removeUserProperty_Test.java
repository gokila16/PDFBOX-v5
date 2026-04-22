package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PDUserAttributeObject_removeUserProperty_Test {

    private PDUserAttributeObject userAttributeObject;
    private PDUserProperty mockUserProperty;
    private COSDictionary mockCOSDictionary;

    @BeforeEach
    void setUp() {
        userAttributeObject = new PDUserAttributeObject();
        mockUserProperty = mock(PDUserProperty.class);
        mockCOSDictionary = mock(COSDictionary.class);
        
        // Mocking the behavior of getCOSObject() to return a mock COSDictionary
        when(userAttributeObject.getCOSObject()).thenReturn(mockCOSDictionary);
    }

    @Test
    void testRemoveUserProperty_WhenUserPropertyIsNotNull_AndExistsInCOSArray() {
        // Arrange
        when(mockUserProperty.getCOSObject()).thenReturn(COSName.P);
        // Assuming the remove method accepts a String or some other type instead of COSName
        when(mockCOSDictionary.remove(COSName.P.getName())).thenReturn(true);

        // Act
        userAttributeObject.removeUserProperty(mockUserProperty);

        // Assert
        verify(mockCOSDictionary).remove(COSName.P.getName());
        // Assuming notifyChanged() is a method that can be verified
        // This would require a spy or a way to check if it was called
        // verify(userAttributeObject).notifyChanged(); // Uncomment if notifyChanged is verifiable
    }

    @Test
    void testRemoveUserProperty_WhenUserPropertyIsNull() {
        // Act
        userAttributeObject.removeUserProperty(null);

        // Assert
        verify(mockCOSDictionary, never()).remove(any());
    }

    @Test
    void testRemoveUserProperty_WhenUserPropertyDoesNotExistInCOSArray() {
        // Arrange
        when(mockUserProperty.getCOSObject()).thenReturn(COSName.P);
        when(mockCOSDictionary.remove(COSName.P.getName())).thenReturn(false);

        // Act
        userAttributeObject.removeUserProperty(mockUserProperty);

        // Assert
        verify(mockCOSDictionary).remove(COSName.P.getName());
        // Assuming notifyChanged() is a method that can be verified
        // verify(userAttributeObject, never()).notifyChanged(); // Uncomment if notifyChanged is verifiable
    }
}