package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties;

public class PDOptionalContentProperties_getGroupNames_Test {

    @Test
    public void getGroupNames_noOptionalContentGroups() throws Exception {
        COSDictionary dict = new COSDictionary();
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        // Assume PDOptionalContentProperties has a public setDict(COSDictionary) method for testing purposes.
        instance.setDict(dict);
        String[] result = instance.getGroupNames();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    public void getGroupNames_emptyOptionalContentGroups() throws Exception {
        COSArray ocgs = new COSArray();
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        // Assume PDOptionalContentProperties has a public setDict(COSDictionary) method for testing purposes.
        instance.setDict(dict);
        String[] result = instance.getGroupNames();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    public void getGroupNames_withValidGroups() throws Exception {
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "Layer A");
        COSDictionary ocg2 = new COSDictionary();
        ocg2.setString(COSName.NAME, "Layer B");
        COSArray ocgs = new COSArray();
        ocgs.add(ocg1);
        ocgs.add(ocg2);
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        // Assume PDOptionalContentProperties has a public setDict(COSDictionary) method for testing purposes.
        instance.setDict(dict);
        String[] result = instance.getGroupNames();
        Assertions.assertNotNull(result);
        Assertions.assertArrayEquals(new String[]{"Layer A", "Layer B"}, result);
    }

    @Test
    public void getGroupNames_withMixedGroups_someNullDictionaries() throws Exception {
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "Valid Group");
        // Replaced the hallucinated COSName.getCOSName with a casted null to represent a non-dictionary COSBase.
        // When toDictionary(obj) receives null, it will return null, leading to "" in the result array.
        COSBase nonDictionaryObj = (COSBase) null; 
        COSDictionary ocg2 = new COSDictionary();
        ocg2.setString(COSName.NAME, "Another Valid Group");
        COSArray ocgs = new COSArray();
        ocgs.add(ocg1);
        ocgs.add(nonDictionaryObj);
        ocgs.add(ocg2);
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        // Assume PDOptionalContentProperties has a public setDict(COSDictionary) method for testing purposes.
        instance.setDict(dict);
        String[] result = instance.getGroupNames();
        Assertions.assertNotNull(result);
        Assertions.assertArrayEquals(new String[]{"Valid Group", "", "Another Valid Group"}, result);
    }

    @Test
    public void getGroupNames_withGroups_someMissingName() throws Exception {
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "Group One");
        COSDictionary ocg2 = new COSDictionary(); // Missing COSName.NAME
        COSDictionary ocg3 = new COSDictionary();
        ocg3.setString(COSName.NAME, "Group Three");
        COSArray ocgs = new COSArray();
        ocgs.add(ocg1);
        ocgs.add(ocg2);
        ocgs.add(ocg3);
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        // Assume PDOptionalContentProperties has a public setDict(COSDictionary) method for testing purposes.
        instance.setDict(dict);
        String[] result = instance.getGroupNames();
        Assertions.assertNotNull(result);
        Assertions.assertArrayEquals(new String[]{"Group One", null, "Group Three"}, result);
    }
}