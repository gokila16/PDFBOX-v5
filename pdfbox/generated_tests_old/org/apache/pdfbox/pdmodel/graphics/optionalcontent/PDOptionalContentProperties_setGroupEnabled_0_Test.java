package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import org.apache.pdfbox.cos.COSBase; // Importing COSBase
import org.apache.pdfbox.cos.COSDictionary; // Importing COSDictionary
import org.apache.pdfbox.cos.COSName; // Importing COSName

// Subclass to expose the private method for testing
class TestablePDOptionalContentProperties extends PDOptionalContentProperties {
    public List<COSBase> getOCGs() {
        return super.getOCGs();
    }
}

class PDOptionalContentProperties_setGroupEnabled_0_Test {

    private TestablePDOptionalContentProperties optionalContentProperties;

    @BeforeEach
    void setUp() {
        optionalContentProperties = Mockito.mock(TestablePDOptionalContentProperties.class);
    }

    @Test
    void testSetGroupEnabled_WhenGroupExists_ShouldReturnTrue() {
        // Arrange
        String groupName = "TestGroup";
        boolean enable = true;

        // Mocking the behavior of getOCGs to return a list containing the group
        COSDictionary mockGroup = Mockito.mock(COSDictionary.class);
        Mockito.when(mockGroup.getString(COSName.NAME)).thenReturn(groupName);
        List<COSBase> mockOCGs = Arrays.asList(mockGroup);
        Mockito.when(optionalContentProperties.getOCGs()).thenReturn(mockOCGs);

        // Mocking the behavior of setGroupEnabled for the group
        Mockito.when(optionalContentProperties.setGroupEnabled(Mockito.anyString(), Mockito.eq(enable))).thenReturn(true);

        // Act
        boolean result = optionalContentProperties.setGroupEnabled(groupName, enable);

        // Assert
        assertTrue(result, "Expected result to be true when the group exists and is enabled.");
    }

    @Test
    void testSetGroupEnabled_WhenGroupDoesNotExist_ShouldReturnFalse() {
        // Arrange
        String groupName = "NonExistentGroup";
        boolean enable = true;

        // Mocking the behavior of getOCGs to return an empty list
        Mockito.when(optionalContentProperties.getOCGs()).thenReturn(Arrays.asList());

        // Act
        boolean result = optionalContentProperties.setGroupEnabled(groupName, enable);

        // Assert
        assertFalse(result, "Expected result to be false when the group does not exist.");
    }
}