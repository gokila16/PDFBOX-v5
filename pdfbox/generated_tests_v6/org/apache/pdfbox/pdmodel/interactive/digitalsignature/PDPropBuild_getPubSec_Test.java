package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPropBuild_getPubSec_Test {

    @Test
    public void getPubSec_happyPath() throws Exception {
        COSDictionary pubSecDic = new COSDictionary();
        PDPropBuild instance = new PDPropBuild();
        instance.setItem(COSName.PUB_SEC, (COSObjectable) pubSecDic);
        PDPropBuildDataDict pubSec = instance.getPubSec();
        Assertions.assertNotNull(pubSec);
    }

    @Test
    public void getPubSec_noPubSecKey() throws Exception {
        PDPropBuild instance = new PDPropBuild();
        instance.setItem(COSName.PUB_SEC, (COSObjectable) null);
        PDPropBuildDataDict pubSec = instance.getPubSec();
        Assertions.assertNull(pubSec);
    }

    @Test
    public void getPubSec_nullDictionary() throws Exception {
        PDPropBuild instance = new PDPropBuild();
        Assertions.assertThrows(NullPointerException.class, () -> instance.getPubSec());
    }
}