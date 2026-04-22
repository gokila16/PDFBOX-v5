package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropBuildDataDict;

public class PDPropBuild_getApp_Test {

    @Test
    void getAppReturnsNullWhenAppDictionaryIsNotPresent() throws Exception {
        // Setup:
        PDPropBuild instance = new PDPropBuild();
        // Assuming PDPropBuild extends COSDictionary or provides access to its internal dictionary.
        // removeItem ensures that getCOSDictionary(COSName.APP) will return null.
        instance.removeItem(COSName.APP);

        // Method calls:
        PDPropBuildDataDict result = instance.getApp();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getAppReturnsPDPropBuildDataDictWhenAppDictionaryIsPresent() throws Exception {
        // Setup:
        PDPropBuild instance = new PDPropBuild();
        // Create a COSDictionary to be associated with COSName.APP.
        COSDictionary appDic = new COSDictionary();
        // Assuming PDPropBuild extends COSDictionary or provides access to its internal dictionary.
        // setItem ensures that getCOSDictionary(COSName.APP) will return appDic.
        instance.setItem(COSName.APP, appDic);

        // Method calls:
        PDPropBuildDataDict result = instance.getApp();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDPropBuildDataDict.class, result);
    }
}