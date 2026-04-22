package org.apache.pdfbox.pdmodel.documentinterchange.markedcontent;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class PDPropertyList_create_Test {

    @Test
    public void testCreateWithDefaultPropertyList() {
        // Arrange
        COSDictionary dictionary = new COSDictionary();
        // No type set, should default to PDPropertyList

        // Act
        PDPropertyList propertyList = PDPropertyList.create(dictionary);

        // Assert
        assertInstanceOf(PDPropertyList.class, propertyList, 
            "Expected a PDPropertyList instance when no type is specified");
    }

    // Additional tests can be added here if necessary, but they must comply with the available classes.
}