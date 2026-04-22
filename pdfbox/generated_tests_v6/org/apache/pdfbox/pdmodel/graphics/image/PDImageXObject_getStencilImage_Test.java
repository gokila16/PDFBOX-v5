package org.apache.pdfbox.pdmodel.graphics.image;

import java.awt.Paint;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject; // Assuming PDImageXObject is the correct class to import

public class PDImageXObject_getStencilImage_Test {

    @Test
    public void happyPathGetStencilImage() throws IOException, URISyntaxException {
        // Create a valid PDImageXObject object (replace with actual construction code).
        PDImageXObject pdImage = PDImageXObject.createFromFile("path/to/image"); // Replace with actual construction code
        // Create a valid Paint object (replace with actual construction code).
        Paint paint = new Paint() {
            // Provide a concrete implementation of Paint
            @Override
            public PaintContext createContext(ColorModel cm, Rectangle deviceBounds, Rectangle2D userBounds, AffineTransform xform, RenderingHints hints) {
                return null; // Provide a valid implementation
            }
        }; // Replace with actual construction code

        BufferedImage stencilImage = SampledImageReader.getStencilImage(pdImage, paint);
        Assertions.assertNotNull(stencilImage); // Check that the returned image is not null.
    }

    @Test
    public void illegalStateExceptionWhenNotStencil() throws Exception {
        // Create a PDImageXObject object that is not a stencil (replace with actual construction code).
        PDImageXObject pdImage = PDImageXObject.createFromFile("path/to/non-stencil/image"); // Replace with actual construction code

        IllegalStateException exception = Assertions.assertThrows(IllegalStateException.class, () -> pdImage.getStencilImage(paint));
        Assertions.assertEquals("Image is not a stencil", exception.getMessage()); // Check the exception message.
    }

    @Test
    public void nullPaintThrowsNullPointerException() throws Exception {
        // Create a valid PDImageXObject object (replace with actual construction code).
        PDImageXObject pdImage = PDImageXObject.createFromFile("path/to/image"); // Replace with actual construction code

        NullPointerException exception = Assertions.assertThrows(NullPointerException.class, () -> pdImage.getStencilImage(null));
        Assertions.assertNotNull(exception); // Check that the exception is not null.
    }
}