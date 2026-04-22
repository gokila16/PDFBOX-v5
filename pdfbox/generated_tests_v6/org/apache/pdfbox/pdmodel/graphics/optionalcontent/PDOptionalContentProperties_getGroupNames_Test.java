package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class PDOptionalContentProperties_getGroupNames_Test {

    @Test
    public void happyPathTest() throws Exception {
        COSArray ocgs = new COSArray();
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "Group1");
        COSDictionary ocg2 = new COSDictionary();
        ocg2.setString(COSName.NAME, "Group2");
        ocgs.add(ocg1);
        ocgs.add(ocg2);
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        instance.setItem(COSName.OCGS, (COSBase) ocgs);
        String[] result = instance.getGroupNames();
        assertArrayEquals(new String[]{"Group1", "Group2"}, result);
    }

    @Test
    public void emptyGroupNamesTest() throws Exception {
        COSArray ocgs = new COSArray();
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        instance.setItem(COSName.OCGS, (COSBase) ocgs);
        String[] result = instance.getGroupNames();
        assertArrayEquals(new String[0], result);
    }

    @Test
    public void nullGroupNameTest() throws Exception {
        COSArray ocgs = new COSArray();
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, null); // Simulating a null group name
        ocgs.add(ocg1);
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        instance.setItem(COSName.OCGS, (COSBase) ocgs);
        String[] result = instance.getGroupNames();
        assertArrayEquals(new String[]{""}, result);
    }
}