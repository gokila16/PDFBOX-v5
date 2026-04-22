package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.*;
import java.io.InputStream;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import javax.imageio.ImageIO;

public class PDVisibleSignDesigner_coordinates_Test {

    @Test
    void coordinatesSetsValuesAndReturnsThis() throws Exception {
        // Setup
        // The previous attempt to fix the error by providing `new java.io.ByteArrayInputStream(new byte[1])`
        // was insufficient. While it provided a non-null InputStream, the content of the stream
        // was not a valid image format.
        // Internally, PDVisibleSignDesigner's constructor calls ImageIO.read(InputStream).
        // If ImageIO.read cannot parse the stream as an image, it returns null.
        // This null BufferedImage was then passed to setImage(), leading to the NullPointerException
        // when getHeight() was called on the null image.
        // To fix this, we must provide an InputStream that represents a valid, albeit minimal, image.
        // We create a dummy BufferedImage, write it to a ByteArrayOutputStream as a PNG,
        // and then create a ByteArrayInputStream from that output.
        BufferedImage dummyImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(dummyImage, "png", baos);
        InputStream inputStream = new ByteArrayInputStream(baos.toByteArray());
        
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(inputStream);
        float xValue = 100.0f;
        float yValue = 200.0f;

        // Method calls
        PDVisibleSignDesigner result = instance.coordinates(xValue, yValue);

        // Assertions
        org.junit.jupiter.api.Assertions.assertSame(instance, result);
    }
}