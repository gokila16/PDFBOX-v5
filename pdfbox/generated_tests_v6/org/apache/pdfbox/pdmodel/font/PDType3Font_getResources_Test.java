package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDResources;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType3Font_getResources_Test {

    @Test
    public void happyPathGetResources() throws IOException {
        COSDictionary mockDict = new COSDictionary();
        PDType3Font instance = new PDType3Font(mockDict);
        PDResources resources = instance.getResources();
        Assertions.assertNotNull(resources);
    }

    @Test
    public void edgeCaseGetResourcesWhenResourcesNull() throws IOException {
        COSDictionary mockDict = new COSDictionary();
        // TODO: Set up mockDict to return a valid COSDictionary when getCOSDictionary is called
        PDType3Font instance = new PDType3Font(mockDict);
        PDResources resources = instance.getResources();
        Assertions.assertNotNull(resources);
    }

    @Test
    public void expectedExceptionGetResourcesWhenResourcesNull() throws Exception {
        PDType3Font instance = new PDType3Font((COSDictionary) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getResources());
    }
}