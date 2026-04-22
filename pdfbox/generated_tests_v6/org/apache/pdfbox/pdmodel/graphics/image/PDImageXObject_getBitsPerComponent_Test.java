package org.apache.pdfbox.pdmodel.graphics.image;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDImageXObject_getBitsPerComponent_Test {

    @Test
    public void happyPathTest() throws IOException {
        PDImageXObject pdImageXObject = new PDImageXObject(/* setup code to create a valid PDImageXObject with BITS_PER_COMPONENT */);
        COSName.clearResources();
        var cosObject = pdImageXObject.getCOSObject();
        int expectedValue = /* expected value based on the setup */;
        int actualValue = cosObject.getInt(COSName.BITS_PER_COMPONENT, COSName.BITS_PER_COMPONENT);
        Assertions.assertEquals(expectedValue, actualValue);
    }

    @Test
    public void stencilCaseTest() throws Exception {
        PDImageXObject pdImageXObject = new PDImageXObject(/* setup code to create a stencil PDImageXObject */);
        Assertions.assertEquals(1, pdImageXObject.getBitsPerComponent());
    }

    @Test
    public void nullInputTest() throws Exception {
        PDImageXObject pdImageXObject = null;
        Assertions.assertThrows(NullPointerException.class, () -> pdImageXObject.getBitsPerComponent());
    }
}