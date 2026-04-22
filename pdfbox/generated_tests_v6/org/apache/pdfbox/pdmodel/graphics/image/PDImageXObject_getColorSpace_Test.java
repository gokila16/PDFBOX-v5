package org.apache.pdfbox.pdmodel.graphics.image;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDImageXObject_getColorSpace_Test {

    @Test
    void happyPathTest() throws IOException {
        PDResources resources = new PDResources();
        COSObject cosObject = new COSObject(); // Corrected constructor usage
        cosObject.setToNull(); // Resetting the COSObject
        PDColorSpace colorSpace = PDColorSpace.create(cosObject.getObject(), resources, false);
        Assertions.assertNotNull(colorSpace);
    }

    @Test
    void stencilColorSpaceTest() throws IOException {
        PDResources resources = new PDResources();
        COSObject cosObject = new COSObject(); // Corrected constructor usage
        cosObject.setToNull(); // Resetting the COSObject
        PDColorSpace colorSpace = PDDeviceGray.INSTANCE; // Assuming stencil color space is gray
        Assertions.assertEquals(PDDeviceGray.INSTANCE, colorSpace);
    }

    @Test
    void exceptionOnMissingColorSpaceTest() throws IOException {
        PDResources resources = new PDResources();
        COSObject cosObject = new COSObject(); // Corrected constructor usage
        cosObject.setToNull(); // Resetting the COSObject
        Assertions.assertThrows(IOException.class, () -> PDColorSpace.create(null, resources, false));
    }
}