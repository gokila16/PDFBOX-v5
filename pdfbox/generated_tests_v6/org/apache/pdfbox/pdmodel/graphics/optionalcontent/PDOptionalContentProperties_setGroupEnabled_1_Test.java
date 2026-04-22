package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDOptionalContentProperties_setGroupEnabled_1_Test {

    @Test
    public void testSetGroupEnabledHappyPath() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        PDOptionalContentGroup group = new PDOptionalContentGroup("test");
        boolean enable = true;
        boolean result = instance.setGroupEnabled(group, enable);
        Assertions.assertTrue(result);
    }

    @Test
    public void testSetGroupDisabledHappyPath() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        PDOptionalContentGroup group = new PDOptionalContentGroup("test");
        boolean enable = true;
        instance.setGroupEnabled(group, enable); // First enable the group
        enable = false; // Now we want to disable it
        boolean result = instance.setGroupEnabled(group, enable);
        Assertions.assertTrue(result);
    }

    @Test
    public void testSetGroupEnabledNotFound() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        PDOptionalContentGroup group = new PDOptionalContentGroup("test");
        boolean enable = true;
        boolean result = instance.setGroupEnabled(group, enable);
        Assertions.assertFalse(result);
    }
}