package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.File;
import java.io.IOException;

public class PDVisibleSignDesigner_yAxis_Test {

    @Test
    void yAxis_positiveValue_returnsSelf() throws Exception {
        InputStream imageStream = null;
        try {
            // Setup:
            // The original error "input == null!" occurred because the PDVisibleSignDesigner constructor
            // was called with a null InputStream, which then caused ImageIO.read to fail.
            // To fix this, we provide a valid (non-null) InputStream.
            // We assume a dummy image file named "dummy.png" exists in the src/test/resources directory.
            // FIX: Use getClass().getResourceAsStream() to reliably load the resource from the classpath,
            // addressing the FileNotFoundException caused by FileInputStream's relative path issues.
            imageStream = getClass().getResourceAsStream("/dummy.png");
            PDVisibleSignDesigner instance = new PDVisibleSignDesigner(imageStream);
            float yAxis = 100.5f;
            // Method calls:
            PDVisibleSignDesigner result = instance.yAxis(yAxis);
            // Assertions:
            Assertions.assertSame(instance, result);
        } finally {
            if (imageStream != null) {
                imageStream.close(); // Ensure the stream is closed to prevent resource leaks
            }
        }
    }

    @Test
    void yAxis_negativeValue_returnsSelf() throws Exception {
        InputStream imageStream = null;
        try {
            // Setup:
            // Fix: Provide a valid InputStream instead of null
            // FIX: Use getClass().getResourceAsStream() to reliably load the resource from the classpath.
            imageStream = getClass().getResourceAsStream("/dummy.png");
            PDVisibleSignDesigner instance = new PDVisibleSignDesigner(imageStream);
            float yAxis = -50.0f;
            // Method calls:
            PDVisibleSignDesigner result = instance.yAxis(yAxis);
            // Assertions:
            Assertions.assertSame(instance, result);
        } finally {
            if (imageStream != null) {
                imageStream.close(); // Ensure the stream is closed to prevent resource leaks
            }
        }
    }

    @Test
    void yAxis_zeroValue_returnsSelf() throws Exception {
        InputStream imageStream = null;
        try {
            // Setup:
            // Fix: Provide a valid InputStream instead of null
            // FIX: Use getClass().getResourceAsStream() to reliably load the resource from the classpath.
            imageStream = getClass().getResourceAsStream("/dummy.png");
            PDVisibleSignDesigner instance = new PDVisibleSignDesigner(imageStream);
            float yAxis = 0.0f;
            // Method calls:
            PDVisibleSignDesigner result = instance.yAxis(yAxis);
            // Assertions:
            Assertions.assertSame(instance, result);
        } finally {
            if (imageStream != null) {
                imageStream.close(); // Ensure the stream is closed to prevent resource leaks
            }
        }
    }
}