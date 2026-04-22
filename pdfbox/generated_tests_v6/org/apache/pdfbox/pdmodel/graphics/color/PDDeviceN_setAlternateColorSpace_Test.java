package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDeviceN_setAlternateColorSpace_Test {

    @Test
    public void setAlternateColorSpace_validInput() throws Exception {
        PDDeviceN instance = new PDDeviceN();
        COSBase colorSpace = new COSBase() {
            @Override
            public void accept(org.apache.pdfbox.cos.ICOSVisitor visitor) {
                // Implementation for the abstract method
            }
        };
        PDColorSpace cs = PDColorSpace.create(colorSpace, null, false);
        instance.setAlternateColorSpace(cs);
        Assertions.assertNotNull(instance.getAlternateColorSpace());
    }

    @Test
    public void setAlternateColorSpace_nullInput() throws Exception {
        PDDeviceN instance = new PDDeviceN();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setAlternateColorSpace(null));
    }

    @Test
    public void setAlternateColorSpace_edgeCase() throws Exception {
        PDDeviceN instance = new PDDeviceN();
        COSBase colorSpace = new COSBase() {
            @Override
            public void accept(org.apache.pdfbox.cos.ICOSVisitor visitor) {
                // Implementation for the abstract method
            }
        };
        PDColorSpace cs = PDColorSpace.create(colorSpace, null, false);
        instance.setAlternateColorSpace(cs);
        Assertions.assertNotNull(instance.getAlternateColorSpace());
    }
}