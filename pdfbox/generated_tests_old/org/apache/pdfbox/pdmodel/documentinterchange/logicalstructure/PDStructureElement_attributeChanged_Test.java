package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PDStructureElement_attributeChanged_Test {

    private PDStructureElement pdStructureElement;
    private PDAttributeObject mockAttributeObject;

    @BeforeEach
    void setUp() {
        // Assuming PDStructureNode is a valid class and we can create an instance of it
        PDStructureNode mockNode = mock(PDStructureNode.class);
        pdStructureElement = new PDStructureElement("TestElement", mockNode);
        mockAttributeObject = mock(PDAttributeObject.class);
    }

    @Test
    void testAttributeChanged_WhenAttributeExists_UpdatesRevisionNumber() {
        // Arrange
        COSName attributeKey = COSName.A;
        COSArray existingArray = new COSArray();
        existingArray.add(mockAttributeObject.getCOSObject());
        existingArray.add(COSInteger.get(1)); // Initial revision number
        pdStructureElement.getCOSObject().setItem(attributeKey, existingArray);
        
        // Mocking getCOSObject to return a COSDictionary
        COSDictionary mockCOSDictionary = mock(COSDictionary.class);
        when(mockAttributeObject.getCOSObject()).thenReturn(mockCOSDictionary);
        when(mockCOSDictionary.getCOSObject()).thenReturn(COSName.A);

        // Act
        pdStructureElement.attributeChanged(mockAttributeObject);

        // Assert
        COSArray updatedArray = (COSArray) pdStructureElement.getCOSObject().getDictionaryObject(attributeKey);
        assertEquals(2, ((COSInteger) updatedArray.get(1)).intValue(), "The revision number should be updated to the current revision number.");
    }

    @Test
    void testAttributeChanged_WhenAttributeDoesNotExist_CreatesNewArray() {
        // Arrange
        COSName attributeKey = COSName.A;
        COSDictionary mockCOSDictionary = mock(COSDictionary.class);
        when(mockAttributeObject.getCOSObject()).thenReturn(mockCOSDictionary);
        when(mockCOSDictionary.getCOSObject()).thenReturn(COSName.A);

        // Act
        pdStructureElement.attributeChanged(mockAttributeObject);

        // Assert
        COSArray newArray = (COSArray) pdStructureElement.getCOSObject().getDictionaryObject(attributeKey);
        assertEquals(2, newArray.size(), "The new array should contain two elements.");
        assertEquals(mockAttributeObject.getCOSObject(), newArray.get(0), "The first element should be the attribute object.");
        assertEquals(1, ((COSInteger) newArray.get(1)).intValue(), "The second element should be the initial revision number.");
    }
}