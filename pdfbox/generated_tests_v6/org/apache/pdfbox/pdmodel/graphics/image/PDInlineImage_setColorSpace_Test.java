package org.apache.pdfbox.pdmodel.graphics.image;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDResources;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDInlineImage_setColorSpace_Test {

    private final PDInlineImage parameters = new PDInlineImage(new COSDictionary(), new byte[0], new PDResources());

    @Test
    public void setColorSpace_validColorSpace() throws IOException {
        PDColorSpace colorSpace = PDDeviceGray.create((COSBase) null, new PDResources(), false); // Provide valid parameters for create method
        parameters.setColorSpace(colorSpace);
        Assertions.assertNotNull(parameters.getItem(COSName.CS));
    }

    @Test
    public void setColorSpace_nullColorSpace() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> parameters.setColorSpace(null));
    }

    @Test
    public void setColorSpace_edgeCase() throws IOException {
        PDColorSpace colorSpace = PDDeviceGray.create((COSBase) null, new PDResources(), false); // Provide valid parameters for create method
        parameters.setColorSpace(colorSpace);
        Assertions.assertEquals(colorSpace, parameters.getItem(COSName.CS));
    }
}