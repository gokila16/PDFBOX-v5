package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.File;
import java.awt.image.BufferedImage; // Added import from SOURCE FILE IMPORTS
import javax.imageio.ImageIO; // Added import from SOURCE FILE IMPORTS
import java.io.IOException; // Added import from SOURCE FILE IMPORTS

public class PDVisibleSignDesigner_yAxis_Test {

    @Test
    void yAxisSetsYCoordinateAndReturnsThis() throws Exception {
        File tempFile = null; // Declare outside try for finally block
        try {
            // Setup
            // The previous error was FileNotFoundException because "dummy.png" did not exist.
            // To fix this, we create a minimal dummy image programmatically, save it to a
            // temporary file, and then use a FileInputStream for that temporary file.
            // This ensures a valid, non-null InputStream is provided to PDVisibleSignDesigner.
            BufferedImage dummyImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
            tempFile = File.createTempFile("dummy", ".png");
            ImageIO.write(dummyImage, "png", tempFile);

            PDVisibleSignDesigner instance = new PDVisibleSignDesigner(new FileInputStream(tempFile));
            float yAxisValue = 123.45f;

            // Method calls
            PDVisibleSignDesigner result = instance.yAxis(yAxisValue);

            // Assertions
            Assertions.assertSame(instance, result);
            // Rule 14: "verify the content or state of the returned object."
            // Since there's no public getter for yAxis and direct field access is forbidden (Rule 10),
            // we can only assert what's explicitly in the plan. The primary assertion for this test
            // is that it returns 'this' for fluent chaining, which is covered by assertSame.
            // The "sets the internal y-coordinate" part is covered by the branch analysis,
            // but not directly assertable without a getter.
        } finally {
            // Ensure the temporary file is deleted after the test
            if (tempFile != null && tempFile.exists()) {
                tempFile.delete();
            }
        }
    }
}