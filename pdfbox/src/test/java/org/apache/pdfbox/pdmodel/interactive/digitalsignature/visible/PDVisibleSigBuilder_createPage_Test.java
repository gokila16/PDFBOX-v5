package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import javax.imageio.ImageIO;

public class PDVisibleSigBuilder_createPage_Test {

    @Test
    public void createPageWithValidProperties() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();

        // Create a minimal valid image stream to satisfy the PDVisibleSignDesigner constructor
        BufferedImage dummyImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(dummyImage, "png", baos);
        ByteArrayInputStream imageStream = new ByteArrayInputStream(baos.toByteArray());

        // The original error was due to passing null to the InputStream-expecting constructor,
        // which then caused ImageIO.read(null) to throw IllegalArgumentException.
        // We now provide a valid (though minimal) image stream.
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner(imageStream);
        properties.pageWidth(100.0f);
        properties.height(200.0f);

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.createPage(properties));
    }

    @Test
    public void createPageWithNullPropertiesThrowsNullPointerException() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDVisibleSignDesigner properties = null;

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.createPage(properties));
    }
}