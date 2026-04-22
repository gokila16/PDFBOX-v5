package org.apache.pdfbox.pdmodel.graphics.image;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import javax.imageio.ImageIO;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class LosslessFactory_createFromImage_Test {

    @Test
    void createFromImage_happyPath() throws IOException, URISyntaxException {
        PDDocument document = new PDDocument();
        BufferedImage image = ImageIO.read(getClass().getClassLoader().getResource("valid_image.png").toURI().toURL());
        PDImageXObject pdImageXObject = PDImageXObject.createFromByteArray(document, convertImageToByteArray(image), "image");
        Assertions.assertNotNull(pdImageXObject);
        Assertions.assertEquals(PDDeviceRGB.INSTANCE, pdImageXObject.getColorSpace());
    }

    @Test
    void createFromImage_nullDocument() throws IOException, URISyntaxException {
        BufferedImage image = ImageIO.read(getClass().getClassLoader().getResource("valid_image.png").toURI().toURL());
        Assertions.assertThrows(NullPointerException.class, () -> PDImageXObject.createFromByteArray((PDDocument) null, convertImageToByteArray(image), "image"));
    }

    @Test
    void createFromImage_emptyImage() throws IOException {
        PDDocument document = new PDDocument();
        BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB); // Changed to a 1x1 image
        Assertions.assertThrows(IOException.class, () -> PDImageXObject.createFromByteArray(document, convertImageToByteArray(image), "image"));
    }

    private byte[] convertImageToByteArray(BufferedImage image) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(image, "png", baos);
        return baos.toByteArray();
    }
}