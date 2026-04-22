package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSDictionary; // Importing COSDictionary
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString; // Importing COSString
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

class PDDefaultAttributeObject_getAttributeNames_Test {

    private PDDefaultAttributeObject pdDefaultAttributeObject;

    @BeforeEach
    void setUp() {
        pdDefaultAttributeObject = mock(PDDefaultAttributeObject.class);
    }

    @Test
    void testGetAttributeNames_ReturnsCorrectAttributeNames() {
        // Arrange
        when(pdDefaultAttributeObject.getCOSObject()).thenReturn(createMockCOSObjectWithAttributes());
        when(pdDefaultAttributeObject.getAttributeNames()).thenCallRealMethod(); // Call the real method

        // Act
        List<String> attributeNames = pdDefaultAttributeObject.getAttributeNames();

        // Assert
        List<String> expectedAttributeNames = Arrays.asList("Attribute1", "Attribute2", "Attribute3");
        assertEquals(expectedAttributeNames, attributeNames, "The attribute names should match the expected values.");
    }

    private COSDictionary createMockCOSObjectWithAttributes() {
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.getPDFName("Attribute1"), new COSString("Value1"));
        cosDictionary.setItem(COSName.getPDFName("Attribute2"), new COSString("Value2"));
        cosDictionary.setItem(COSName.getPDFName("Attribute3"), new COSString("Value3"));
        cosDictionary.setItem(COSName.O, new COSString("ValueO")); // This should be filtered out
        return cosDictionary;
    }
}