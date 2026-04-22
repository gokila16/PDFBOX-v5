package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPropBuild_getFilter_Test {

    @Test
    public void getFilterReturnsNonNullWhenFilterDictionaryExists() throws Exception {
        COSDictionary filterDic = new COSDictionary();
        PDPropBuild instance = new PDPropBuild();
        instance.dictionary = new COSDictionary(); // Initialize the dictionary
        instance.dictionary.setItem(COSName.FILTER, filterDic);
        PDPropBuildDataDict filter = instance.getFilter();
        Assertions.assertNotNull(filter);
    }

    @Test
    public void getFilterReturnsNullWhenFilterDictionaryDoesNotExist() throws Exception {
        PDPropBuild instance = new PDPropBuild();
        instance.dictionary = new COSDictionary(); // Initialize the dictionary
        PDPropBuildDataDict filter = instance.getFilter();
        Assertions.assertNull(filter);
    }

    @Test
    public void getFilterThrowsNullPointerExceptionWhenDictionaryIsNull() throws Exception {
        PDPropBuild instance = new PDPropBuild();
        instance.dictionary = null; // TODO: Ensure this is a valid way to set the dictionary to null
        Assertions.assertThrows(NullPointerException.class, () -> instance.getFilter());
    }
}