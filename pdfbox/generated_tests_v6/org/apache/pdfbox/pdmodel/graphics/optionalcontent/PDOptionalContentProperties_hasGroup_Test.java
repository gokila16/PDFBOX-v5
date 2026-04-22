package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PDOptionalContentProperties_hasGroup_Test {

    @Test
    void hasGroupReturnsTrueForExistingGroup() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        String groupName = "test";
        String[] layers = new String[]{"test", "anotherGroup"};
        instance.setGroupNames(layers); // Assuming a method to set group names exists
        assertTrue(instance.hasGroup(groupName));
    }

    @Test
    void hasGroupReturnsFalseForNonExistingGroup() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        String groupName = "nonExistentGroup";
        String[] layers = new String[]{"test", "anotherGroup"};
        instance.setGroupNames(layers); // Assuming a method to set group names exists
        assertFalse(instance.hasGroup(groupName));
    }

    @Test
    void hasGroupThrowsNullPointerExceptionForNullGroupName() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        assertThrows(NullPointerException.class, () -> instance.hasGroup((String) null));
    }
}