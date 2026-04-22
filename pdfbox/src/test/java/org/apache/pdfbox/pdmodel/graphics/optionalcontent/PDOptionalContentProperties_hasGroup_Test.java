package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.pdmodel.documentinterchange.optionalcontent.PDOptionalContentProperties;

public class PDOptionalContentProperties_hasGroup_Test {

    @Test
    void hasGroup_emptyGroups_returnsFalse() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        String groupName = "test";
        boolean result = instance.hasGroup(groupName);
        assertEquals(false, result);
    }

    @Test
    void hasGroup_groupExists_returnsTrue() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        instance.addGroup("test", true);
        String groupName = "test";
        boolean result = instance.hasGroup(groupName);
        assertEquals(true, result);
    }

    @Test
    void hasGroup_groupDoesNotExist_returnsFalse() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        instance.addGroup("otherGroup", true);
        String groupName = "test";
        boolean result = instance.hasGroup(groupName);
        assertEquals(false, result);
    }

    @Test
    void hasGroup_multipleGroups_targetExists() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        instance.addGroup("groupA", true);
        instance.addGroup("test", true);
        instance.addGroup("groupC", true);
        String groupName = "test";
        boolean result = instance.hasGroup(groupName);
        assertEquals(true, result);
    }

    @Test
    void hasGroup_multipleGroups_targetDoesNotExist() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        instance.addGroup("groupA", true);
        instance.addGroup("groupB", true);
        instance.addGroup("groupC", true);
        String groupName = "test";
        boolean result = instance.hasGroup(groupName);
        assertEquals(false, result);
    }

    @Test
    void hasGroup_nullGroupName_throwsNullPointerException() {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        instance.addGroup("someGroup", true);
        String groupName = (String) null;
        assertThrows(NullPointerException.class, () -> instance.hasGroup(groupName));
    }
}