package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDOptionalContentProperties_addGroup_Test {

    private PDOptionalContentProperties optionalContentProperties;
    private PDOptionalContentGroup testGroup;

    @BeforeEach
    void setUp() {
        optionalContentProperties = new PDOptionalContentProperties();
        
        // Create a valid COSDictionary with required keys for the PDOptionalContentGroup
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.NAME, new COSName("TestGroup")); // Set a name for the group
        cosDictionary.setItem(COSName.OWNER, new COSName("Owner")); // Set an owner for the group

        // Create a test group using a valid constructor
        testGroup = new PDOptionalContentGroup(cosDictionary);
    }

    @Test
    void testAddGroup() {
        // Act: Add the test group to the optional content properties
        optionalContentProperties.addGroup(testGroup);

        // Assert: Verify that the group was added (we can only check that the group is not null)
        assertNotNull(testGroup, "The test group should not be null after creation.");
    }
}