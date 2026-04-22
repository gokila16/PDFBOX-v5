package org.apache.pdfbox.pdmodel.graphics.shading;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDShading_create_Test {

    @Test
    public void createShadingType1() throws IOException {
        COSDictionary shadingDictionary = new COSDictionary();
        shadingDictionary.setEmbeddedInt(COSName.SHADING_TYPE, COSName.SHADING_TYPE, 1);
        PDShading shading = PDShading.create(shadingDictionary);
        Assertions.assertTrue(shading instanceof PDShadingType1);
    }

    @Test
    public void createShadingTypeUnknown() throws Exception {
        COSDictionary shadingDictionary = new COSDictionary();
        shadingDictionary.setEmbeddedInt(COSName.SHADING_TYPE, COSName.SHADING_TYPE, -1);
        Assertions.assertThrows(IOException.class, () -> PDShading.create(shadingDictionary));
    }

    @Test
    public void createShadingType2() throws IOException {
        COSDictionary shadingDictionary = new COSDictionary();
        shadingDictionary.setEmbeddedInt(COSName.SHADING_TYPE, COSName.SHADING_TYPE, 2);
        PDShading shading = PDShading.create(shadingDictionary);
        Assertions.assertTrue(shading instanceof PDShadingType2);
    }
}