package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDResources_getShading_Test {

    @Test
    public void getShading_existingShading() throws IOException {
        PDResources instance = new PDResources();
        COSName name = new COSName("validShadingName");
        PDShading shading = instance.getShading(name);
        Assertions.assertNotNull(shading);
    }

    @Test
    public void getShading_nonExistingShading() throws IOException {
        PDResources instance = new PDResources();
        COSName name = new COSName("nonExistingShadingName");
        PDShading shading = instance.getShading(name);
        Assertions.assertNull(shading);
    }

    @Test
    public void getShading_ioException() throws IOException {
        PDResources instance = new PDResources();
        COSName name = new COSName("invalidShadingName"); // Assuming this will cause an IOException
        Assertions.assertThrows(IOException.class, () -> instance.getShading(name));
    }
}