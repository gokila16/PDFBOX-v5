package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;

public class PDOptionalContentProperties_getGroupNames_Test {

    @Test
    public void getGroupNames_noOcgsEntryInDict() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        PDOptionalContentProperties instance = new PDOptionalContentProperties(dict);
        // Method calls:
        String[] result = instance.getGroupNames();
        // Assertions:
        assertArrayEquals(new String[0], result);
    }

    @Test
    public void getGroupNames_emptyOcgsArray() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        COSArray ocgs = new COSArray();
        dict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(dict);
        // Method calls:
        String[] result = instance.getGroupNames();
        // Assertions:
        assertArrayEquals(new String[0], result);
    }

    @Test
    public void getGroupNames_singleValidGroup() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        COSArray ocgs = new COSArray();
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "Layer1");
        ocgs.add(ocg1);
        dict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(dict);
        // Method calls:
        String[] result = instance.getGroupNames();
        // Assertions:
        assertArrayEquals(new String[]{"Layer1"}, result);
    }

    @Test
    public void getGroupNames_multipleValidGroups() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        COSArray ocgs = new COSArray();
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "LayerA");
        COSDictionary ocg2 = new COSDictionary();
        ocg2.setString(COSName.NAME, "LayerB");
        ocgs.add(ocg1);
        ocgs.add(ocg2);
        dict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(dict);
        // Method calls:
        String[] result = instance.getGroupNames();
        // Assertions:
        assertArrayEquals(new String[]{"LayerA", "LayerB"}, result);
    }

    @Test
    public void getGroupNames_groupWithNullDictionary() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        COSArray ocgs = new COSArray();
        COSString invalidObj = new COSString("This is not a dictionary"); // toDictionary(COSString) would return null
        ocgs.add(invalidObj);
        dict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(dict);
        // Method calls:
        String[] result = instance.getGroupNames();
        // Assertions:
        assertArrayEquals(new String[]{""}, result);
    }

    @Test
    public void getGroupNames_mixedValidAndNullDictionaries() throws Exception {
        // Setup:
        COSDictionary dict = new COSDictionary();
        COSArray ocgs = new COSArray();
        COSDictionary ocg1 = new COSDictionary();
        ocg1.setString(COSName.NAME, "ValidLayer");
        COSString invalidObj = new COSString("NotADict");
        COSDictionary ocg2 = new COSDictionary();
        ocg2.setString(COSName.NAME, "AnotherValidLayer");
        ocgs.add(ocg1);
        ocgs.add(invalidObj);
        ocgs.add(ocg2);
        dict.setItem(COSName.OCGS, ocgs);
        PDOptionalContentProperties instance = new PDOptionalContentProperties(dict);
        // Method calls:
        String[] result = instance.getGroupNames();
        // Assertions:
        assertArrayEquals(new String[]{"ValidLayer", "", "AnotherValidLayer"}, result);
    }
}