package org.apache.pdfbox.pdmodel.graphics.color;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDResources;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDeviceN_setAttributes_Test {

    @Test
    public void setAttributes_happyPath() throws IOException {
        PDDeviceN instance = new PDDeviceN(); // Assuming PDDeviceN is a valid class
        PDDeviceNAttributes attributes = new PDDeviceNAttributes(); // Assuming PDDeviceNAttributes is a valid class
        instance.setAttributes(attributes);
        Assertions.assertEquals(attributes, instance.getAttributes());
    }

    @Test
    public void setAttributes_nullInput() throws Exception {
        PDDeviceN instance = new PDDeviceN(); // Assuming PDDeviceN is a valid class
        instance.setAttributes((PDDeviceNAttributes) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getAttributes());
    }

    @Test
    public void setAttributes_edgeCase() throws IOException {
        PDDeviceN instance = new PDDeviceN(); // Assuming PDDeviceN is a valid class
        PDDeviceNAttributes attributes = new PDDeviceNAttributes(); // Assuming PDDeviceNAttributes is a valid class
        instance.setAttributes(attributes);
        Assertions.assertEquals(attributes, instance.getAttributes());
    }
}