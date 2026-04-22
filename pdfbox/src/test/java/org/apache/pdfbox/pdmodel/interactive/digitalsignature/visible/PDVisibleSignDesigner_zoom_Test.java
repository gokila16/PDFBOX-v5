package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class PDVisibleSignDesigner_zoom_Test {

    @Test
    void zoomWithPositivePercent() throws Exception {
        // Setup:
        BufferedImage dummyImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ImageIO.write(dummyImage, "png", os);
        InputStream imageStream = new ByteArrayInputStream(os.toByteArray());

        try (InputStream designerStream = imageStream) {
            PDVisibleSignDesigner instance = new PDVisibleSignDesigner(designerStream);
            float percent = 10.0f;
            // Method calls:
            PDVisibleSignDesigner result = instance.zoom(percent);
            // Assertions:
            Assertions.assertSame(instance, result);
        }
    }

    @Test
    void zoomWithNegativePercent() throws Exception {
        // Setup:
        BufferedImage dummyImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ImageIO.write(dummyImage, "png", os);
        InputStream imageStream = new ByteArrayInputStream(os.toByteArray());

        try (InputStream designerStream = imageStream) {
            PDVisibleSignDesigner instance = new PDVisibleSignDesigner(designerStream);
            float percent = -5.0f;
            // Method calls:
            PDVisibleSignDesigner result = instance.zoom(percent);
            // Assertions:
            Assertions.assertSame(instance, result);
        }
    }

    @Test
    void zoomWithZeroPercent() throws Exception {
        // Setup:
        BufferedImage dummyImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ImageIO.write(dummyImage, "png", os);
        InputStream imageStream = new ByteArrayInputStream(os.toByteArray());

        try (InputStream designerStream = imageStream) {
            PDVisibleSignDesigner instance = new PDVisibleSignDesigner(designerStream);
            float percent = 0.0f;
            // Method calls:
            PDVisibleSignDesigner result = instance.zoom(percent);
            // Assertions:
            Assertions.assertSame(instance, result);
        }
    }

    @Test
    void zoomWithLargePositivePercent() throws Exception {
        // Setup:
        BufferedImage dummyImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ImageIO.write(dummyImage, "png", os);
        InputStream imageStream = new ByteArrayInputStream(os.toByteArray());

        try (InputStream designerStream = imageStream) {
            PDVisibleSignDesigner instance = new PDVisibleSignDesigner(designerStream);
            float percent = 500.0f;
            // Method calls:
            PDVisibleSignDesigner result = instance.zoom(percent);
            // Assertions:
            Assertions.assertSame(instance, result);
        }
    }

    @Test
    void zoomWithLargeNegativePercent() throws Exception {
        // Setup:
        BufferedImage dummyImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ImageIO.write(dummyImage, "png", os);
        InputStream imageStream = new ByteArrayInputStream(os.toByteArray());

        try (InputStream designerStream = imageStream) {
            PDVisibleSignDesigner instance = new PDVisibleSignDesigner(designerStream);
            float percent = -99.0f;
            // Method calls:
            PDVisibleSignDesigner result = instance.zoom(percent);
            // Assertions:
            Assertions.assertSame(instance, result);
        }
    }

    @Test
    void zoomWithNaNPercent() throws Exception {
        // Setup:
        BufferedImage dummyImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ImageIO.write(dummyImage, "png", os);
        InputStream imageStream = new ByteArrayInputStream(os.toByteArray());

        try (InputStream designerStream = imageStream) {
            PDVisibleSignDesigner instance = new PDVisibleSignDesigner(designerStream);
            float percent = Float.NaN;
            // Method calls:
            PDVisibleSignDesigner result = instance.zoom(percent);
            // Assertions:
            Assertions.assertSame(instance, result);
        }
    }

    @Test
    void zoomWithPositiveInfinityPercent() throws Exception {
        // Setup:
        BufferedImage dummyImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ImageIO.write(dummyImage, "png", os);
        InputStream imageStream = new ByteArrayInputStream(os.toByteArray());

        try (InputStream designerStream = imageStream) {
            PDVisibleSignDesigner instance = new PDVisibleSignDesigner(designerStream);
            float percent = Float.POSITIVE_INFINITY;
            // Method calls:
            PDVisibleSignDesigner result = instance.zoom(percent);
            // Assertions:
            Assertions.assertSame(instance, result);
        }
    }

    @Test
    void zoomWithNegativeInfinityPercent() throws Exception {
        // Setup:
        BufferedImage dummyImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ImageIO.write(dummyImage, "png", os);
        InputStream imageStream = new ByteArrayInputStream(os.toByteArray());

        try (InputStream designerStream = imageStream) {
            PDVisibleSignDesigner instance = new PDVisibleSignDesigner(designerStream);
            float percent = Float.NEGATIVE_INFINITY;
            // Method calls:
            PDVisibleSignDesigner result = instance.zoom(percent);
            // Assertions:
            Assertions.assertSame(instance, result);
        }
    }
}