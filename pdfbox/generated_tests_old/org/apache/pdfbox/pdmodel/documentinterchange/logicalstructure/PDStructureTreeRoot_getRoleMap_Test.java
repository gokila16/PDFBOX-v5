package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PDStructureTreeRoot_getRoleMap_Test {

    private PDStructureTreeRoot pdStructureTreeRoot;
    private COSDictionary mockCOSDictionary;

    @BeforeEach
    void setUp() {
        pdStructureTreeRoot = mock(PDStructureTreeRoot.class);
        mockCOSDictionary = mock(COSDictionary.class);
        
        // Mocking the behavior of getCOSObject().getCOSDictionary(COSName.ROLE_MAP)
        when(pdStructureTreeRoot.getCOSObject()).thenReturn(mockCOSDictionary);
    }

    @Test
    void testGetRoleMap_ReturnsEmptyMap_WhenRoleMapDoesNotExist() {
        // Arrange
        when(mockCOSDictionary.getCOSDictionary(COSName.ROLE_MAP)).thenReturn(null);

        // Act
        Map<String, Object> actualRoleMap = pdStructureTreeRoot.getRoleMap();

        // Assert
        assertEquals(new HashMap<>(), actualRoleMap, "The role map should be empty when no role map exists.");
    }

    @Test
    void testGetRoleMap_ReturnsEmptyMap_WhenRoleMapIsEmpty() {
        // Arrange
        when(mockCOSDictionary.getCOSDictionary(COSName.ROLE_MAP)).thenReturn(mockCOSDictionary);
        when(mockCOSDictionary.isEmpty()).thenReturn(true); // Simulate an empty role map

        // Act
        Map<String, Object> actualRoleMap = pdStructureTreeRoot.getRoleMap();

        // Assert
        assertEquals(new HashMap<>(), actualRoleMap, "The role map should be empty when the role map is empty.");
    }
}