package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PDStructureElement_getStandardStructureType_Test {

    private TestPDStructureElement pdStructureElement;

    @BeforeEach
    void setUp() {
        pdStructureElement = mock(TestPDStructureElement.class);
    }

    @Test
    void testGetStandardStructureType_WhenTypeIsMapped_ReturnsMappedValue() {
        // Arrange
        String expectedStandardType = "MappedType";
        String actualType = "OriginalType";
        
        // Mocking the behavior of getStructureType and getRoleMap
        when(pdStructureElement.getStructureType()).thenReturn(actualType);
        
        Map<String, Object> roleMap = new HashMap<>();
        roleMap.put(actualType, expectedStandardType);
        when(pdStructureElement.getRoleMap()).thenReturn(roleMap);
        
        // Act
        String result = pdStructureElement.getStandardStructureType();
        
        // Assert
        assertEquals(expectedStandardType, result, "The standard structure type should be the mapped value.");
    }

    @Test
    void testGetStandardStructureType_WhenTypeIsNotMapped_ReturnsOriginalType() {
        // Arrange
        String originalType = "UnmappedType";
        
        // Mocking the behavior of getStructureType and getRoleMap
        when(pdStructureElement.getStructureType()).thenReturn(originalType);
        when(pdStructureElement.getRoleMap()).thenReturn(new HashMap<>());
        
        // Act
        String result = pdStructureElement.getStandardStructureType();
        
        // Assert
        assertEquals(originalType, result, "The standard structure type should be the original type when not mapped.");
    }

    // Subclass to expose the private method for testing
    private static class TestPDStructureElement extends PDStructureElement {
        public TestPDStructureElement(String type, PDStructureNode parent) {
            super(type, parent);
        }

        // Mocking the getRoleMap method
        public Map<String, Object> getRoleMap() {
            return super.getRoleMap();
        }
    }
}