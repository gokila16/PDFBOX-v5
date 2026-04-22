package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.awt.image.BufferedImage; // Added for the fix
import javax.imageio.ImageIO; // Added for the fix
import java.io.ByteArrayOutputStream; // Added for the fix

public class PDVisibleSignDesigner_pageWidth_Test {

    // Assuming PDVisibleSignDesigner is a class that exists in the project
    // and has a constructor PDVisibleSignDesigner(InputStream)
    // and a method public PDVisibleSignDesigner pageWidth(float pageWidth)
    // For compilation purposes, a dummy class might be needed if not in classpath,
    // but the prompt implies it's an existing class.
    // For the purpose of this test generation, we assume it's available.

    // Dummy PDVisibleSignDesigner class for compilation if not in classpath
    // In a real scenario, this would be provided by the project's dependencies.
    /*
    static class PDVisibleSignDesigner {
        private float pageWidth;

        public PDVisibleSignDesigner(InputStream is) {
            // Dummy constructor implementation
        }

        public PDVisibleSignDesigner pageWidth(float pageWidth) {
            this.pageWidth = pageWidth;
            return this;
        }

        public float getPageWidth() {
            return pageWidth;
        }
    }
    */

    @Test
    void pageWidthReturnsThisInstance() throws Exception {
        // Setup
        // The original code passed new ByteArrayInputStream(new byte[0]) to the constructor.
        // This empty stream caused ImageIO.read() (internally called by PDVisibleSignDesigner's constructor)
        // to return null, leading to a NullPointerException when getHeight() was invoked on the null image.
        // FIX: Create a minimal valid BufferedImage and provide its byte stream to the constructor.
        BufferedImage dummyImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(dummyImage, "png", baos); // Write a dummy image to the stream
        InputStream imageStream = new ByteArrayInputStream(baos.toByteArray());

        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(imageStream); // This is line 44

        float testPageWidth = 100.5f;

        // Method calls
        PDVisibleSignDesigner result = instance.pageWidth(testPageWidth);

        // Assertions
        org.junit.jupiter.api.Assertions.assertSame(instance, result);
        // The plan does not explicitly ask to assert the field value,
        // only that the method returns 'this'.
        // If it did, it would look like:
        // org.junit.jupiter.api.Assertions.assertEquals(testPageWidth, instance.getPageWidth(), 0.001f);
    }
}