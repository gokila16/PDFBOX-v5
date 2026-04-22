package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPropBuild_getApp_Test {

    @Test
    public void happyPathGetApp() throws Exception {
        COSDictionary appDic = new COSDictionary();
        appDic.setItem(COSName.APP, new COSObjectable() {
            @Override
            public COSDictionary getCOSObject() {
                return appDic;
            }
        });
        PDPropBuild instance = new PDPropBuild(appDic);
        PDPropBuildDataDict app = instance.getApp();
        Assertions.assertNotNull(app);
        Assertions.assertTrue(app instanceof PDPropBuildDataDict);
    }

    @Test
    public void nullAppDictionary() throws Exception {
        COSDictionary appDic = new COSDictionary();
        PDPropBuild instance = new PDPropBuild(appDic);
        PDPropBuildDataDict app = instance.getApp();
        Assertions.assertNull(app);
    }

    @Test
    public void edgeCaseAppDictionary() throws Exception {
        COSDictionary appDic = new COSDictionary();
        PDPropBuild instance = new PDPropBuild(appDic);
        PDPropBuildDataDict app = instance.getApp();
        Assertions.assertNull(app);
    }
}