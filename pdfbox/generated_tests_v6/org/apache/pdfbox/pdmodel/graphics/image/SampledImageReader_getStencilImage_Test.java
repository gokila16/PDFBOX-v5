package org.apache.pdfbox.pdmodel.graphics.image;

import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.graphics.image.PDImage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SampledImageReader_getStencilImage_Test {

    @Test
    public void happyPathTest() throws IOException {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("valid_stencil_image.pdf");
        PDImage pdImage = PDImage.load(inputStream); // Corrected line to properly load PDImage
        Paint paint = java.awt.Color.BLACK;
        BufferedImage result = SampledImageReader.getStencilImage(pdImage, paint);
        Assertions.assertNotNull(result);
        int expectedWidth = 100; // Set the expected width
        int expectedHeight = 100; // Set the expected height
        Assertions.assertEquals(expectedWidth, result.getWidth());
        Assertions.assertEquals(expectedHeight, result.getHeight());
    }

    @Test
    public void illegalStateExceptionTest() throws IOException {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("invalid_stencil_image.pdf");
        PDImage pdImage = PDImage.load(inputStream); // Corrected line to properly load PDImage
        Paint paint = java.awt.Color.BLACK;
        Assertions.assertThrows(IllegalStateException.class, () -> SampledImageReader.getStencilImage(pdImage, paint));
    }
}