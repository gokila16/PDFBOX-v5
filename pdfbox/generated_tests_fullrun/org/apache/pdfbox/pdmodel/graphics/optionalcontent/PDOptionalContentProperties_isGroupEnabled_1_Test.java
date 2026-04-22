package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties.BaseState;

public class PDOptionalContentProperties_isGroupEnabled_1_Test
{
    @Test
    public void isGroupEnabled_groupNull_baseStateOn() throws Exception
    {
        // Scenario: Verifies that if the group is null and the base state is ON, the method returns true.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 9.
        // Setup:
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        instance.setBaseState(PDOptionalContentProperties.BaseState.ON);
        PDOptionalContentGroup group = null;
        // Method calls:
        boolean result = instance.isGroupEnabled(group);
        // Assertions:
        Assertions.assertTrue(result);
    }

    @Test
    public void isGroupEnabled_groupNull_baseStateOff() throws Exception
    {
        // Scenario: Verifies that if the group is null and the base state is OFF, the method returns false.
        // Covers branches: Branch 1 (false), Branch 2 (true), Branch 9.
        // Setup:
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        instance.setBaseState(PDOptionalContentProperties.BaseState.OFF);
        PDOptionalContentGroup group = null;
        // Method calls:
        boolean result = instance.isGroupEnabled(group);
        // Assertions:
        Assertions.assertFalse(result);
    }

    @Test
    public void isGroupEnabled_groupNull_baseStateUnchanged() throws Exception
    {
        // Scenario: Verifies that if the group is null and the base state is UNCHANGED, the method returns true.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 9.
        // Setup:
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        instance.setBaseState(PDOptionalContentProperties.BaseState.UNCHANGED); // Assumes COSName.N represents UNCHANGED state
        PDOptionalContentGroup group = null;
        // Method calls:
        boolean result = instance.isGroupEnabled(group);
        // Assertions:
        Assertions.assertTrue(result);
    }
}