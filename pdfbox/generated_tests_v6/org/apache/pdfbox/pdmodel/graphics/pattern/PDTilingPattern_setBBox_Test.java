package org.apache.pdfbox.pdmodel.graphics.pattern;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDTilingPattern_setBBox_Test {

    @Test
    public void testSetBBoxWithValidRectangle() throws IOException, URISyntaxException {
        PDTilingPattern instance = new PDTilingPattern();
        PDRectangle bbox = new PDRectangle();
        instance.setBBox(bbox);
        Assertions.assertNotNull(instance.getCOSObject().getItem(COSName.BBOX));
    }

    @Test
    public void testSetBBoxWithNull() throws Exception {
        PDTilingPattern instance = new PDTilingPattern();
        instance.setBBox((PDRectangle) null);
        Assertions.assertNull(instance.getCOSObject().getItem(COSName.BBOX));
    }

    @Test
    public void testSetBBoxWithEmptyRectangle() throws IOException, URISyntaxException {
        PDTilingPattern instance = new PDTilingPattern();
        PDRectangle bbox = new PDRectangle(0, 0, 0, 0);
        instance.setBBox(bbox);
        Assertions.assertNotNull(instance.getCOSObject().getItem(COSName.BBOX));
    }
}