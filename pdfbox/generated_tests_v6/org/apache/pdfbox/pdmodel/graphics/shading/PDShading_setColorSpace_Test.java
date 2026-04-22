package org.apache.pdfbox.pdmodel.graphics.shading;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDCalGray;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDShading_setColorSpace_Test {

    @Test
    public void setColorSpace_validColorSpace() throws Exception {
        PDShading instance = new PDShading() {
            @Override
            public void setColorSpace(PDColorSpace colorSpace) {
                super.setColorSpace(colorSpace);
            }
        };
        PDColorSpace colorSpace = new PDCalGray();
        instance.setColorSpace(colorSpace);
        Assertions.assertNotNull(instance.getColorSpace());
    }

    @Test
    public void setColorSpace_nullColorSpace() throws Exception {
        PDShading instance = new PDShading() {
            @Override
            public void setColorSpace(PDColorSpace colorSpace) {
                super.setColorSpace(colorSpace);
            }
        };
        instance.setColorSpace((PDColorSpace) null);
        Assertions.assertNull(instance.getColorSpace());
    }

    @Test
    public void setColorSpace_edgeCase() throws Exception {
        PDShading instance = new PDShading() {
            @Override
            public void setColorSpace(PDColorSpace colorSpace) {
                super.setColorSpace(colorSpace);
            }
        };
        PDColorSpace colorSpace = new PDCalGray();
        instance.setColorSpace(colorSpace);
        instance.setColorSpace(colorSpace);
        Assertions.assertEquals(colorSpace, instance.getColorSpace());
    }
}