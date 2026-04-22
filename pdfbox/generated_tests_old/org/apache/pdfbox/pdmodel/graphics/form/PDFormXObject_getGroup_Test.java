package org.apache.pdfbox.pdmodel.graphics.form;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDTransparencyGroupAttributes;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDFormXObject_getGroup_Test {

    private PDFormXObject pdFormXObject;
    private COSDictionary mockDictionary;
    private COSObject mockCOSObject;

    @BeforeEach
    void setUp() {
        // Create a mock PDStream to pass to the PDFormXObject constructor
        PDStream mockStream = mock(PDStream.class);
        mockCOSObject = mock(COSObject.class);
        mockDictionary = mock(COSDictionary.class);

        // Set up the mock to return a valid COSObject
        when(mockStream.getCOSObject()).thenReturn(mockCOSObject);
        when(mockCOSObject.getDictionary()).thenReturn(mockDictionary);

        pdFormXObject = new PDFormXObject(mockStream); // Use the appropriate constructor
    }

    @Test
    void testGetGroup_WhenGroupIsNull_ShouldReturnPDTransparencyGroupAttributes() {
        // Arrange
        when(mockDictionary.getDictionary(COSName.GROUP)).thenReturn(null);

        // Act
        PDTransparencyGroupAttributes result = pdFormXObject.getGroup();

        // Assert
        assertNotNull(result, "Expected PDTransparencyGroupAttributes to be non-null");
    }

    @Test
    void testGetGroup_WhenGroupIsAlreadyInitialized_ShouldReturnExistingGroup() {
        // Arrange
        PDTransparencyGroupAttributes existingGroup = new PDTransparencyGroupAttributes(mockDictionary);
        when(mockDictionary.getDictionary(COSName.GROUP)).thenReturn(existingGroup.getCOSObject());

        // Act
        PDTransparencyGroupAttributes result = pdFormXObject.getGroup();

        // Assert
        assertNotNull(result, "Expected PDTransparencyGroupAttributes to be non-null");
        assertSame(existingGroup, result, "Expected to return the existing group instance");
    }
}