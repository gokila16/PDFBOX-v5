package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PDOptionalContentProperties_isGroupEnabled_0_Test {

    @Test
    public void isGroupEnabled_happyPath() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        COSArray ocgs = new COSArray();
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setName(COSName.NAME, "test");
        // Assume isGroupEnabled(new PDOptionalContentGroup(ocg1)) returns true
        ocgs.add(ocg1);
        instance.setItem(COSName.OCGS, ocgs); // Corrected method to set OCGs
        String groupName = "test";
        boolean result = instance.isGroupEnabled(groupName);
        assertTrue(result, "Expected group to be enabled");
    }

    @Test
    public void isGroupEnabled_noGroups() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        COSArray ocgs = new COSArray();
        instance.setItem(COSName.OCGS, ocgs); // Corrected method to set OCGs
        String groupName = "test";
        boolean result = instance.isGroupEnabled(groupName);
        assertFalse(result, "Expected no groups to be enabled");
    }

    @Test
    public void isGroupEnabled_groupNameNotFound() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        COSArray ocgs = new COSArray();
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setName(COSName.NAME, "otherGroup");
        ocgs.add(ocg1);
        instance.setItem(COSName.OCGS, ocgs); // Corrected method to set OCGs
        String groupName = "test";
        boolean result = instance.isGroupEnabled(groupName);
        assertFalse(result, "Expected group to be disabled");
    }
}