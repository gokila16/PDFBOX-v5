package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import java.util.ArrayList;
import java.util.Collection;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDOptionalContentProperties_isGroupEnabled_1_Test {

    @Test
    public void testIsGroupEnabledWhenGroupIsEnabled() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        PDOptionalContentGroup group = new PDOptionalContentGroup("test");
        COSArray onArray = new COSArray();
        onArray.add(group); // Use the group directly
        COSDictionary d = new COSDictionary();
        d.setItem(COSName.ON, onArray);
        instance.setItem(COSName.OCGS, d);
        Assertions.assertTrue(instance.isGroupEnabled(group));
    }

    @Test
    public void testIsGroupEnabledWhenGroupIsDisabled() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        PDOptionalContentGroup group = new PDOptionalContentGroup("test");
        COSArray offArray = new COSArray();
        offArray.add(group); // Use the group directly
        COSDictionary d = new COSDictionary();
        d.setItem(COSName.OFF, offArray);
        instance.setItem(COSName.OCGS, d);
        Assertions.assertFalse(instance.isGroupEnabled(group));
    }

    @Test
    public void testIsGroupEnabledWhenGroupIsNull() throws Exception {
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        Assertions.assertTrue(instance.isGroupEnabled((PDOptionalContentGroup) null));
    }
}