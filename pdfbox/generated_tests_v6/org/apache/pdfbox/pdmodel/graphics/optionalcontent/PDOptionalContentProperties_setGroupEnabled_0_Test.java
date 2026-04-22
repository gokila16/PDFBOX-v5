package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDOptionalContentProperties_setGroupEnabled_0_Test {

    @Test
    public void setGroupEnabled_happyPath() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        String groupName = "test";
        boolean enable = true;
        boolean result = instance.setGroupEnabled(groupName, enable);
        Assertions.assertTrue(result);
    }

    @Test
    public void setGroupEnabled_noGroupsModified() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        String groupName = "nonExistentGroup";
        boolean enable = true;
        boolean result = instance.setGroupEnabled(groupName, enable);
        Assertions.assertFalse(result);
    }

    @Test
    public void setGroupEnabled_nullGroupName() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        String groupName = (String) null; // Cast null to String
        boolean enable = true;
        Assertions.assertThrows(NullPointerException.class, () -> instance.setGroupEnabled(groupName, enable));
    }
}