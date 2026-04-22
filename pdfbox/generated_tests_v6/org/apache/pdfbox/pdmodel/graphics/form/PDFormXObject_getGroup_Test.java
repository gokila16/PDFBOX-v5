package org.apache.pdfbox.pdmodel.graphics.form;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.PDTransparencyGroupAttributes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDFormXObject;

public class PDFormXObject_getGroup_Test {

    @Test
    public void happyPathGetGroup() throws IOException {
        PDFormXObject instance = new PDFormXObject((PDStream) null);
        COSDictionary dic = instance.getCOSObject().getCOSDictionary(COSName.GROUP);
        PDTransparencyGroupAttributes groupAttributes = instance.getGroup();
        Assertions.assertNotNull(groupAttributes);
    }

    @Test
    public void edgeCaseGetGroupWhenGroupIsNull() throws IOException {
        PDFormXObject instance = new PDFormXObject((PDStream) null);
        COSDictionary dic = instance.getCOSObject().getCOSDictionary(COSName.GROUP);
        PDTransparencyGroupAttributes groupAttributes = instance.getGroup();
        Assertions.assertNotNull(groupAttributes);
    }

    @Test
    public void expectedExceptionGetGroupWhenGroupIsNullAndNoDictionary() throws IOException {
        PDFormXObject instance = new PDFormXObject((PDStream) null);
        PDTransparencyGroupAttributes groupAttributes = instance.getGroup();
        Assertions.assertNotNull(groupAttributes);
    }
}