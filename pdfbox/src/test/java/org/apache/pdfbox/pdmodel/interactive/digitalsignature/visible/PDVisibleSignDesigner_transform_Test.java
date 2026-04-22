package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage; // Added import for BufferedImage
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream; // Added import for ByteArrayOutputStream
import javax.imageio.ImageIO; // Added import for ImageIO
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDVisibleSignDesigner_transform_Test {

    @Test
    void transformWithNonNullAffineTransform() throws Exception {
        // Setup:
        // The original error "input == null!" occurred because ImageIO.read was called with a null InputStream
        // in the PDVisibleSignDesigner constructor.
        // Replaced (InputStream)null with a non-null, albeit empty, ByteArrayInputStream to resolve this.
        // The current error "Cannot invoke "java.awt.image.BufferedImage.getHeight()" because "image" is null"
        // indicates that ImageIO.read returned null because the ByteArrayInputStream was empty.
        // We need to provide a valid image stream.
        BufferedImage dummyImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(dummyImage, "png", baos);
        InputStream imageStream = new ByteArrayInputStream(baos.toByteArray());
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(imageStream);
        AffineTransform affineTransform = new AffineTransform(1.0, 2.0, 3.0, 4.0, 5.0, 6.0); // Use a non-identity transform for better test coverage

        // Method calls:
        PDVisibleSignDesigner result = instance.transform(affineTransform);

        // Assertions:
        assertSame(instance, result);
    }

    @Test
    void transformWithNullAffineTransform() throws Exception {
        // Setup:
        // The original error "input == null!" occurred because ImageIO.read was called with a null InputStream
        // in the PDVisibleSignDesigner constructor.
        // Replaced (InputStream)null with a non-null, albeit empty, ByteArrayInputStream to resolve this.
        // The current error "Cannot invoke "java.awt.image.BufferedImage.getHeight()" because "image" is null"
        // indicates that ImageIO.read returned null because the ByteArrayInputStream was empty.
        // We need to provide a valid image stream.
        BufferedImage dummyImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(dummyImage, "png", baos);
        InputStream imageStream = new ByteArrayInputStream(baos.toByteArray());
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(imageStream);
        AffineTransform affineTransform = null;

        // Assertions:
        assertThrows(NullPointerException.class, () -> instance.transform(affineTransform));
    }
}