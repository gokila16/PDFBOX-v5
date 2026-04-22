package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class PDOptionalContentProperties_getGroupNames_Test {

    private PDOptionalContentProperties optionalContentProperties;

    @BeforeEach
    void setUp() {
        // Initialize with an empty COSDictionary
        optionalContentProperties = new PDOptionalContentProperties(new COSDictionary());
    }

    @Test
    void testGetGroupNames_WhenNoGroups_ReturnsEmptyArray() {
        // Act
        String[] groupNames = optionalContentProperties.getGroupNames();

        // Assert
        assertArrayEquals(new String[0], groupNames, "Expected an empty array when no optional content groups are present.");
    }

    @Test
    void testGetGroupNames_WhenGroupsPresent_ReturnsCorrectGroupNames() {
        // Arrange
        COSDictionary group1 = new COSDictionary();
        group1.setString(COSName.NAME, "Group 1");
        
        COSDictionary group2 = new COSDictionary();
        group2.setString(COSName.NAME, "Group 2");
        
        COSArray ocgs = new COSArray();
        ocgs.add(group1);
        ocgs.add(group2);
        
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.OCGS, ocgs);
        
        // Initialize with the dictionary containing groups
        optionalContentProperties = new PDOptionalContentProperties(dict);

        // Act
        String[] groupNames = optionalContentProperties.getGroupNames();

        // Assert
        assertArrayEquals(new String[]{"Group 1", "Group 2"}, groupNames, "Expected group names to match the defined optional content groups.");
    }

    @Test
    void testGetGroupNames_WhenGroupIsNull_ReturnsEmptyStringForThatGroup() {
        // Arrange
        COSDictionary group1 = new COSDictionary();
        group1.setString(COSName.NAME, "Group 1");
        
        COSArray ocgs = new COSArray();
        ocgs.add(group1);
        ocgs.add(null); // Adding a null group
        
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.OCGS, ocgs);
        
        // Initialize with the dictionary containing groups
        optionalContentProperties = new PDOptionalContentProperties(dict);

        // Act
        String[] groupNames = optionalContentProperties.getGroupNames();

        // Assert
        assertArrayEquals(new String[]{"Group 1", ""}, groupNames, "Expected the second group name to be an empty string when the group is null.");
    }
}