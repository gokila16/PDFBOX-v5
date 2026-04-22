package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDOptionalContentMembershipDictionary_getOCGs_Test {

    @Test
    public void happyPathWithCOSArray() throws Exception {
        COSArray cosArray = new COSArray();
        COSDictionary cosDictionary = new COSDictionary();
        PDOptionalContentMembershipDictionary instance = new PDOptionalContentMembershipDictionary();
        cosDictionary.setItem(COSName.OCGS, cosArray);
        List<PDPropertyList> oCGs = instance.getOCGs();
        Assertions.assertNotNull(oCGs);
        Assertions.assertTrue(oCGs.isEmpty());
    }

    @Test
    public void happyPathWithCOSDictionary() throws Exception {
        COSDictionary innerDict = new COSDictionary();
        PDOptionalContentMembershipDictionary instance = new PDOptionalContentMembershipDictionary();
        instance.getCOSObject().setItem(COSName.OCGS, innerDict);
        List<PDPropertyList> oCGs = instance.getOCGs();
        Assertions.assertNotNull(oCGs);
        Assertions.assertEquals(1, oCGs.size());
    }

    @Test
    public void edgeCaseWithEmptyOCGs() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        PDOptionalContentMembershipDictionary instance = new PDOptionalContentMembershipDictionary();
        cosDictionary.setItem(COSName.OCGS, null);
        List<PDPropertyList> oCGs = instance.getOCGs();
        Assertions.assertNotNull(oCGs);
        Assertions.assertTrue(oCGs.isEmpty());
    }
}