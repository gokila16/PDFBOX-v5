package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.PDRange;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PDLab_getInitialColor_Test {

    private PDLab instance; // Replace MyClass with the actual class name

    @BeforeEach
    public void setUp() {
        PDRange aRange = new PDRange(0, 1); // Assuming constructor exists
        PDRange bRange = new PDRange(0, 1); // Assuming constructor exists
        instance = new PDLab(new COSArray()); // Corrected line
    }

    @Test
    public void getInitialColor_happyPath() throws Exception {
        PDColor initialColor = instance.getInitialColor();
        Assertions.assertNotNull(initialColor);
        Assertions.assertArrayEquals(new float[] {0, 0, 0}, initialColor.getComponents());
    }

    @Test
    public void getInitialColor_edgeCase() throws Exception {
        PDRange aRange = new PDRange(1, 2); // Assuming constructor exists
        PDRange bRange = new PDRange(1, 2); // Assuming constructor exists
        PDLab instance = new PDLab(new COSArray()); // Corrected line
        PDColor initialColor = instance.getInitialColor();
        Assertions.assertNotNull(initialColor);
        Assertions.assertArrayEquals(new float[] {0, 1, 1}, initialColor.getComponents());
    }

    @Test
    public void getInitialColor_initialColorAlreadySet() throws Exception {
        PDColor initialColorFirstCall = instance.getInitialColor();
        PDColor initialColorSecondCall = instance.getInitialColor();
        Assertions.assertSame(initialColorFirstCall, initialColorSecondCall);
    }
}