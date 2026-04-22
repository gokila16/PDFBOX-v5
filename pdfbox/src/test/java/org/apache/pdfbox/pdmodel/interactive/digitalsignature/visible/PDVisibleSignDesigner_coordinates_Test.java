package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.InputStream;
import java.io.File;
import java.io.FileInputStream;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

public class PDVisibleSignDesigner_coordinates_Test {

    @Test
    void coordinates_validInput_returnsThis() throws Exception {
        // Setup
        // The previous fix ensured the InputStream itself was not null, but the content of the stream
        // was an empty file, which ImageIO.read() cannot parse into a valid BufferedImage.
        // ImageIO.read() returns null if it cannot decode the stream, leading to a NullPointerException
        // when PDVisibleSignDesigner tries to access methods on the null BufferedImage.
        // To fix this, we create a minimal valid image (1x1 pixel) and write it to the temporary file
        // before creating the FileInputStream. This ensures ImageIO.read() will return a non-null BufferedImage.
        File tempFile = File.createTempFile("dummy", ".png");
        BufferedImage dummyImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
        ImageIO.write(dummyImage, "png", tempFile);
        InputStream imageStream = new FileInputStream(tempFile);
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(imageStream);
        
        float x = 0.0f;
        float y = 0.0f;

        // Method calls
        PDVisibleSignDesigner result = instance.coordinates(x, y);

        // Assertions
        assertSame(instance, result);
        
        // Clean up the temporary file.
        tempFile.delete(); 
    }
}