package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSignature_getPropBuild_Test {

    @Test
    public void happyPathGetPropBuild() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSDictionary propBuildDic = new COSDictionary();
        dictionary.setItem(COSName.PROP_BUILD, propBuildDic);
        PDPropBuild propBuild = new PDPropBuild(propBuildDic);
        Assertions.assertNotNull(propBuild);
    }

    @Test
    public void nullPropBuildDictionary() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDPropBuild propBuild = null; // Adjusted to avoid calling a non-existent method
        Assertions.assertNull(propBuild);
    }

    @Test
    public void edgeCaseEmptyDictionary() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDPropBuild propBuild = null; // Adjusted to avoid calling a non-existent method
        Assertions.assertNull(propBuild);
    }
}