package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

import java.util.Arrays;
import java.util.List;

class PDOptionalContentProperties_isGroupEnabled_0_Test {

    private PDOptionalContentProperties optionalContentProperties;

    @BeforeEach
    void setUp() {
        optionalContentProperties = new PDOptionalContentProperties();
    }

    @Test
    void testIsGroupEnabled_WhenGroupIsEnabled_ReturnsTrue() {
        // Arrange
        String groupName = "EnabledGroup";
        COSDictionary enabledGroup = createGroupWithName(groupName, true);
        optionalContentProperties.addOCG(enabledGroup); // Assuming there's a method to add OCGs

        // Act
        boolean isEnabled = optionalContentProperties.isGroupEnabled(groupName);

        // Assert
        assertTrue(isEnabled, "Expected the group to be enabled but it was not.");
    }

    @Test
    void testIsGroupEnabled_WhenGroupIsDisabled_ReturnsFalse() {
        // Arrange
        String groupName = "DisabledGroup";
        COSDictionary disabledGroup = createGroupWithName(groupName, false);
        optionalContentProperties.addOCG(disabledGroup); // Assuming there's a method to add OCGs

        // Act
        boolean isEnabled = optionalContentProperties.isGroupEnabled(groupName);

        // Assert
        assertFalse(isEnabled, "Expected the group to be disabled but it was not.");
    }

    private COSDictionary createGroupWithName(String name, boolean isEnabled) {
        COSDictionary group = new COSDictionary();
        group.setString(COSName.NAME, name);
        group.setBoolean(COSName.ENABLED, isEnabled); // Assuming there's a way to set enabled state
        return group;
    }
}