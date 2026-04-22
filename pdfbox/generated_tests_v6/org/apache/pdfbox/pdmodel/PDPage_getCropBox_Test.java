package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageTree;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPage_getCropBox_Test {

    @Test
    public void happyPathGetCropBox() throws IOException {
        COSArray cropBox = new COSArray();
        cropBox.add(new COSFloat(10));
        cropBox.add(new COSFloat(20));
        cropBox.add(new COSFloat(30));
        cropBox.add(new COSFloat(40));
        PDPage page = new PDPage();
        page.setCropBox(cropBox);
        PDRectangle expectedCropBox = new PDRectangle(10, 20, 20, 20);
        PDRectangle result = page.getCropBox();
        Assertions.assertEquals(expectedCropBox, result);
    }

    @Test
    public void getCropBoxReturnsMediaBoxWhenNoCropBox() throws IOException {
        PDPage page = new PDPage();
        PDRectangle expectedMediaBox = page.getMediaBox();
        PDRectangle result = page.getCropBox();
        Assertions.assertEquals(expectedMediaBox, result);
    }

    @Test
    public void getCropBoxThrowsExceptionForInvalidInput() throws Exception {
        PDPage page = new PDPage();
        Assertions.assertThrows(NullPointerException.class, () -> page.getCropBox());
    }
}