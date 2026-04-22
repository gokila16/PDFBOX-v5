package org.apache.pdfbox.pdmodel.graphics.form;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFormXObject_setBBox_Test {

    @Test
    public void setBBox_happyPath() throws IOException {
        PDFormXObject instance = new PDFormXObject((PDStream) null);
        PDRectangle bbox = new PDRectangle();
        instance.setBBox(bbox);
        Assertions.assertEquals(bbox, instance.getCOSObject().getItem(COSName.BBOX));
    }

    @Test
    public void setBBox_nullInput() throws IOException {
        PDFormXObject instance = new PDFormXObject((PDStream) null);
        instance.setBBox((PDRectangle) null);
        Assertions.assertNull(instance.getCOSObject().getItem(COSName.BBOX));
    }

    @Test
    public void setBBox_edgeCase() throws IOException {
        PDFormXObject instance = new PDFormXObject((PDStream) null);
        PDRectangle bbox = new PDRectangle(0, 0, 0, 0);
        instance.setBBox(bbox);
        Assertions.assertEquals(bbox, instance.getCOSObject().getItem(COSName.BBOX));
    }
}