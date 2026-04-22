package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDUserAttributeObject_setUserProperties_Test {

    private PDUserAttributeObject userAttributeObject;

    @BeforeEach
    public void setUp() {
        userAttributeObject = new PDUserAttributeObject();
    }

    @Test
    public void testSetUserProperties_WithMultipleUserProperties_ShouldStoreCorrectly() {
        // Arrange
        List<PDUserProperty> userProperties = new ArrayList<>();
        PDUserProperty property1 = new PDUserProperty("Author", "John Doe");
        PDUserProperty property2 = new PDUserProperty("Title", "Sample Document");
        userProperties.add(property1);
        userProperties.add(property2);

        // Act
        userAttributeObject.setUserProperties(userProperties);

        // Assert
        COSArray storedProperties = (COSArray) userAttributeObject.getCOSObject().getItem(COSName.P);
        assertEquals(2, storedProperties.size(), "The number of stored user properties should be 2.");
        
        // Assuming PDUserProperty has a method to convert to COSObject or similar
        assertEquals(property1.getCOSObject(), storedProperties.get(0), "The first stored property should match property1.");
        assertEquals(property2.getCOSObject(), storedProperties.get(1), "The second stored property should match property2.");
    }
}