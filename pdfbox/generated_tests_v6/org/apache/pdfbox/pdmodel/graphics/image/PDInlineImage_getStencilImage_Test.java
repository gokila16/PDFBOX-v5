package org.apache.pdfbox.pdmodel.graphics.image;

import java.awt.Paint;
import java.awt.image.BufferedImage;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject; // Use a concrete subclass of PDImage

public class PDInlineImage_getStencilImage_Test {

    @Test
    public void happyPathGetStencilImage() throws IOException {
        // Setup
        PDImageXObject pdImage = PDImageXObject.createFromFile("path/to/image", null); // Provide a valid image file path
        Paint paint = new Paint() { // Use an anonymous class to instantiate Paint
            @Override
            public int getTransparency() {
                return 0; // Provide a simple implementation
            }
        };

        // Method calls
        BufferedImage result = SampledImageReader.getStencilImage(pdImage, paint);

        // Assertions
        Assertions.assertNotNull(result);
    }

    @Test
    public void illegalStateExceptionWhenNotStencil() throws Exception {
        // Setup
        PDImageXObject pdImage = PDImageXObject.createFromFile("path/to/image", null); // Provide a valid image file path
        Paint paint = new Paint() { // Use an anonymous class to instantiate Paint
            @Override
            public int getTransparency() {
                return 0; // Provide a simple implementation
            }
        };

        // Method calls
        IllegalStateException exception = Assertions.assertThrows(IllegalStateException.class, () -> pdImage.getStencilImage(paint));

        // Assertions
        Assertions.assertEquals("Image is not a stencil", exception.getMessage());
    }

    @Test
    public void nullPaintThrowsNullPointerException() throws Exception {
        // Setup
        PDImageXObject pdImage = PDImageXObject.createFromFile("path/to/image", null); // Provide a valid image file path

        // Method calls
        NullPointerException exception = Assertions.assertThrows(NullPointerException.class, () -> pdImage.getStencilImage(null));

        // Assertions
        Assertions.assertNotNull(exception);
    }
}