package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPropBuildDataDict_setOS_Test {

    @Test
    public void setOs_happyPath() throws Exception {
        PDPropBuildDataDict instance = new PDPropBuildDataDict();
        String os = "test";
        instance.setOS(os);
        COSArray osArray = (COSArray) instance.getCOSDictionary().getItem(COSName.OS);
        Assertions.assertEquals("test", osArray.getName(0, null));
    }

    @Test
    public void setOs_nullInput() throws Exception {
        PDPropBuildDataDict instance = new PDPropBuildDataDict();
        String os = null;
        instance.setOS(os);
        Assertions.assertNull(instance.getCOSDictionary().getItem(COSName.OS));
    }

    @Test
    public void setOs_emptyString() throws Exception {
        PDPropBuildDataDict instance = new PDPropBuildDataDict();
        String os = "";
        instance.setOS(os);
        COSArray osArray = (COSArray) instance.getCOSDictionary().getItem(COSName.OS);
        Assertions.assertEquals("", osArray.getName(0, null));
    }
}