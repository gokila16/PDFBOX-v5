package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.*;

class PDOptionalContentProperties_isGroupEnabled_1_Test {

    private PDOptionalContentProperties optionalContentProperties;
    private PDOptionalContentGroup mockGroup;

    @BeforeEach
    void setUp() {
        optionalContentProperties = new PDOptionalContentProperties();
        mockGroup = mock(PDOptionalContentGroup.class);
    }

    @Test
    void testIsGroupEnabled_WhenGroupIsEnabled_ReturnsTrue() {
        // Arrange
        COSDictionary groupDictionary = new COSDictionary();
        groupDictionary.setItem(COSName.getPDFName("Group1"), COSName.getPDFName("Group1"));
        when(mockGroup.getCOSObject()).thenReturn(groupDictionary);

        // Act
        boolean isEnabled = optionalContentProperties.isGroupEnabled((PDOptionalContentGroup) mockGroup);

        // Assert
        assertTrue(isEnabled, "The group should be enabled.");
    }

    @Test
    void testIsGroupEnabled_WhenGroupIsDisabled_ReturnsFalse() {
        // Arrange
        COSDictionary groupDictionary = new COSDictionary();
        groupDictionary.setItem(COSName.getPDFName("Group2"), COSName.getPDFName("Group2"));
        when(mockGroup.getCOSObject()).thenReturn(groupDictionary);

        // Act
        boolean isEnabled = optionalContentProperties.isGroupEnabled((PDOptionalContentGroup) mockGroup);

        // Assert
        assertFalse(isEnabled, "The group should be disabled.");
    }

    @Test
    void testIsGroupEnabled_WhenGroupIsNull_ReturnsBaseState() {
        // Arrange
        optionalContentProperties.setBaseState(PDOptionalContentProperties.BaseState.ON);

        // Act
        boolean isEnabled = optionalContentProperties.isGroupEnabled(null);

        // Assert
        assertTrue(isEnabled, "The base state should be ON, hence the result should be true.");
    }
}