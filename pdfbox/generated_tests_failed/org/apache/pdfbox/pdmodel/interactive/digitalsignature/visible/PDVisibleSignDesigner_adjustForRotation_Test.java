package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.geom.AffineTransform;
import java.io.InputStream;

public class PDVisibleSignDesigner_adjustForRotation_Test {

    @Test
    void adjustForRotation90Degrees() throws Exception {
        // Scenario: Verifies that coordinates, image dimensions, and affine transform are correctly adjusted for a 90-degree rotation.
        // Covers branches: Branch 1
        // Setup:
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream)null);
        // Conceptual setup for internal fields (assuming public setters or direct access for testing purposes)
        instance.rotation = 90;
        instance.xAxis = 10f;
        instance.yAxis = 20f;
        instance.pageWidth = 100f;
        instance.pageHeight = 200f;
        instance.imageWidth = 30f;
        instance.imageHeight = 40f;
        instance.affineTransform = null; // Initial state
        // Method calls:
        PDVisibleSignDesigner result = instance.adjustForRotation();
        // Assertions:
        assertSame(instance, result);
        assertEquals(20f, instance.xAxis, 0.0001f);
        assertEquals(160f, instance.yAxis, 0.0001f); // 200 - 10 - 30
        assertEquals(40f, instance.imageWidth, 0.0001f);
        assertEquals(30f, instance.imageHeight, 0.0001f);
        assertNotNull(instance.affineTransform);
        assertEquals(0f, instance.affineTransform.getScaleX(), 0.0001f);
        assertEquals(40f/30f, instance.affineTransform.getShearY(), 0.0001f);
        assertEquals(-30f/40f, instance.affineTransform.getShearX(), 0.0001f);
        assertEquals(0f, instance.affineTransform.getScaleY(), 0.0001f);
        assertEquals(30f, instance.affineTransform.getTranslateX(), 0.0001f);
        assertEquals(0f, instance.affineTransform.getTranslateY(), 0.0001f);
    }

    @Test
    void adjustForRotation180Degrees() throws Exception {
        // Scenario: Verifies that coordinates and affine transform are correctly adjusted for a 180-degree rotation.
        // Covers branches: Branch 2
        // Setup:
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream)null);
        // Conceptual setup for internal fields
        instance.rotation = 180;
        instance.xAxis = 10f;
        instance.yAxis = 20f;
        instance.pageWidth = 100f;
        instance.pageHeight = 200f;
        instance.imageWidth = 30f;
        instance.imageHeight = 40f;
        instance.affineTransform = null; // Initial state
        // Method calls:
        PDVisibleSignDesigner result = instance.adjustForRotation();
        // Assertions:
        assertSame(instance, result);
        assertEquals(60f, instance.xAxis, 0.0001f); // 100 - 10 - 30
        assertEquals(140f, instance.yAxis, 0.0001f); // 200 - 20 - 40
        assertEquals(30f, instance.imageWidth, 0.0001f); // Unchanged
        assertEquals(40f, instance.imageHeight, 0.0001f); // Unchanged
        assertNotNull(instance.affineTransform);
        assertEquals(-1f, instance.affineTransform.getScaleX(), 0.0001f);
        assertEquals(0f, instance.affineTransform.getShearY(), 0.0001f);
        assertEquals(0f, instance.affineTransform.getShearX(), 0.0001f);
        assertEquals(-1f, instance.affineTransform.getScaleY(), 0.0001f);
        assertEquals(30f, instance.affineTransform.getTranslateX(), 0.0001f);
        assertEquals(40f, instance.affineTransform.getTranslateY(), 0.0001f);
    }

    @Test
    void adjustForRotation270Degrees() throws Exception {
        // Scenario: Verifies that coordinates, image dimensions, and affine transform are correctly adjusted for a 270-degree rotation.
        // Covers branches: Branch 3
        // Setup:
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream)null);
        // Conceptual setup for internal fields
        instance.rotation = 270;
        instance.xAxis = 10f;
        instance.yAxis = 20f;
        instance.pageWidth = 100f;
        instance.pageHeight = 200f;
        instance.imageWidth = 30f;
        instance.imageHeight = 40f;
        instance.affineTransform = null; // Initial state
        // Method calls:
        PDVisibleSignDesigner result = instance.adjustForRotation();
        // Assertions:
        assertSame(instance, result);
        assertEquals(40f, instance.xAxis, 0.0001f); // 100 - 20 - 40
        assertEquals(10f, instance.yAxis, 0.0001f);
        assertEquals(40f, instance.imageWidth, 0.0001f);
        assertEquals(30f, instance.imageHeight, 0.0001f);
        assertNotNull(instance.affineTransform);
        assertEquals(0f, instance.affineTransform.getScaleX(), 0.0001f);
        assertEquals(-40f/30f, instance.affineTransform.getShearY(), 0.0001f);
        assertEquals(30f/40f, instance.affineTransform.getShearX(), 0.0001f);
        assertEquals(0f, instance.affineTransform.getScaleY(), 0.0001f);
        assertEquals(0f, instance.affineTransform.getTranslateX(), 0.0001f);
        assertEquals(40f, instance.affineTransform.getTranslateY(), 0.0001f);
    }

    @Test
    void adjustForRotation0Degrees() throws Exception {
        // Scenario: Verifies that no changes occur when rotation is 0 degrees.
        // Covers branches: Branch 4
        // Setup:
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream)null);
        // Conceptual setup for internal fields
        instance.rotation = 0;
        instance.xAxis = 10f;
        instance.yAxis = 20f;
        instance.pageWidth = 100f;
        instance.pageHeight = 200f;
        instance.imageWidth = 30f;
        instance.imageHeight = 40f;
        instance.affineTransform = null; // Initial state
        // Method calls:
        PDVisibleSignDesigner result = instance.adjustForRotation();
        // Assertions:
        assertSame(instance, result);
        assertEquals(10f, instance.xAxis, 0.0001f);
        assertEquals(20f, instance.yAxis, 0.0001f);
        assertEquals(30f, instance.imageWidth, 0.0001f);
        assertEquals(40f, instance.imageHeight, 0.0001f);
        assertNull(instance.affineTransform); // Should remain null as no transform is applied
    }

    @Test
    void adjustForRotationDefaultCase() throws Exception {
        // Scenario: Verifies that no changes occur for an unsupported rotation value (default case).
        // Covers branches: Branch 5
        // Setup:
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream)null);
        // Conceptual setup for internal fields
        instance.rotation = 360; // An unsupported rotation value
        instance.xAxis = 10f;
        instance.yAxis = 20f;
        instance.pageWidth = 100f;
        instance.pageHeight = 200f;
        instance.imageWidth = 30f;
        instance.imageHeight = 40f;
        instance.affineTransform = null; // Initial state
        // Method calls:
        PDVisibleSignDesigner result = instance.adjustForRotation();
        // Assertions:
        assertSame(instance, result);
        assertEquals(10f, instance.xAxis, 0.0001f);
        assertEquals(20f, instance.yAxis, 0.0001f);
        assertEquals(30f, instance.imageWidth, 0.0001f);
        assertEquals(40f, instance.imageHeight, 0.0001f);
        assertNull(instance.affineTransform); // Should remain null as no transform is applied
    }
}