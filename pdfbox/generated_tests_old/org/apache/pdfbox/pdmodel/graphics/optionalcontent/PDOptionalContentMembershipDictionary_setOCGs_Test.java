package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList; // Import the correct PDPropertyList
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDOptionalContentMembershipDictionary_setOCGs_Test {

    private PDOptionalContentMembershipDictionary optionalContentMembershipDictionary;

    @BeforeEach
    void setUp() {
        optionalContentMembershipDictionary = new PDOptionalContentMembershipDictionary();
    }

    @Test
    void testSetOCGs_WithMultiplePropertyLists_ShouldSetCorrectOCGs() {
        // Arrange
        PDPropertyList propertyList1 = new PDPropertyList();
        PDPropertyList propertyList2 = new PDPropertyList();
        List<PDPropertyList> propertyLists = new ArrayList<>();
        propertyLists.add(propertyList1);
        propertyLists.add(propertyList2);

        // Act
        optionalContentMembershipDictionary.setOCGs(propertyLists);

        // Assert
        COSArray expectedArray = new COSArray();
        expectedArray.add(propertyList1); // Assuming PDPropertyList can be added directly
        expectedArray.add(propertyList2); // Assuming PDPropertyList can be added directly
        assertEquals(expectedArray, optionalContentMembershipDictionary.getItem(COSName.OCGS));
    }

    @Test
    void testSetOCGs_WithEmptyList_ShouldSetEmptyOCGs() {
        // Arrange
        List<PDPropertyList> emptyPropertyLists = new ArrayList<>();

        // Act
        optionalContentMembershipDictionary.setOCGs(emptyPropertyLists);

        // Assert
        COSArray expectedArray = new COSArray();
        assertEquals(expectedArray, optionalContentMembershipDictionary.getItem(COSName.OCGS));
    }
}