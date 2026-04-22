package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.color.ColorSpace;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSeparation_setAlternateColorSpace_Test {

    @Test
    public void setAlternateColorSpace_validColorSpace() throws Exception {
        PDSeparation instance = new PDSeparation();
        PDColorSpace colorSpace = PDColorSpace.create(new COSNull(), null, false); // Using create method
        instance.setAlternateColorSpace(colorSpace);
        Assertions.assertNotNull(instance.getAlternateColorSpace());
        Assertions.assertEquals(colorSpace, instance.getAlternateColorSpace());
    }

    @Test
    public void setAlternateColorSpace_nullColorSpace() throws Exception {
        PDSeparation instance = new PDSeparation();
        PDColorSpace colorSpace = (PDColorSpace) null; // Cast null
        instance.setAlternateColorSpace(colorSpace);
        Assertions.assertNull(instance.getAlternateColorSpace());
    }

    @Test
    public void setAlternateColorSpace_edgeCase() throws Exception {
        PDSeparation instance = new PDSeparation();
        PDColorSpace colorSpace = PDColorSpace.create(new COSNull(), null, false); // Using create method
        instance.setAlternateColorSpace(colorSpace);
        Assertions.assertNotNull(instance.getAlternateColorSpace());
        Assertions.assertEquals(colorSpace, instance.getAlternateColorSpace());
    }
}