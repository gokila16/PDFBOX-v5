package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.geom.GeneralPath;
import java.awt.geom.PathIterator;
import java.util.Arrays;

public class PDRectangle_toGeneralPath_Test {

    // Assuming PDRectangle class is available on the classpath with the following structure:
    // public class PDRectangle {
    //     private float lowerLeftX;
    //     private float lowerLeftY;
    //     private float upperRightX;
    //     private float upperRightY;
    //
    //     public PDRectangle() {
    //         // Default constructor
    //     }
    //
    //     public void setLowerLeftX(float lowerLeftX) { this.lowerLeftX = lowerLeftX; }
    //     public void setLowerLeftY(float lowerLeftY) { this.lowerLeftY = lowerLeftY; }
    //     public void setUpperRightX(float upperRightX) { this.upperRightX = upperRightX; }
    //     public void setUpperRightY(float upperRightY) { this.upperRightY = upperRightY; }
    //
    //     public GeneralPath toGeneralPath() {
    //         GeneralPath path = new GeneralPath();
    //         path.moveTo(lowerLeftX, lowerLeftY);
    //         path.lineTo(upperRightX, lowerLeftY);
    //         path.lineTo(upperRightX, upperRightY);
    //         path.lineTo(lowerLeftX, upperRightY);
    //         path.closePath();
    //         return path;
    //     }
    // }

    @Test
    void toGeneralPath_standardRectangle() throws Exception {
        // Setup:
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(10.0f);
        instance.setLowerLeftY(20.0f);
        instance.setUpperRightX(30.0f);
        instance.setUpperRightY(40.0f);
        // Method calls:
        GeneralPath path = instance.toGeneralPath();
        PathIterator pathIterator = path.getPathIterator(null);
        float[] coords = new float[6];
        // Assertions:
        assertNotNull(path);
        assertEquals(PathIterator.SEG_MOVETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(30.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(30.0f, coords[0], 0.001f);
        assertEquals(40.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(40.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_CLOSE, pathIterator.currentSegment(coords));
        pathIterator.next();
        assertTrue(pathIterator.isDone());
    }

    @Test
    void toGeneralPath_negativeWidthRectangle() throws Exception {
        // Setup:
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(30.0f);
        instance.setLowerLeftY(20.0f);
        instance.setUpperRightX(10.0f);
        instance.setUpperRightY(40.0f);
        // Method calls:
        GeneralPath path = instance.toGeneralPath();
        PathIterator pathIterator = path.getPathIterator(null);
        float[] coords = new float[6];
        // Assertions:
        assertNotNull(path);
        assertEquals(PathIterator.SEG_MOVETO, pathIterator.currentSegment(coords));
        assertEquals(30.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(40.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(30.0f, coords[0], 0.001f);
        assertEquals(40.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_CLOSE, pathIterator.currentSegment(coords));
        pathIterator.next();
        assertTrue(pathIterator.isDone());
    }

    @Test
    void toGeneralPath_negativeHeightRectangle() throws Exception {
        // Setup:
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(10.0f);
        instance.setLowerLeftY(40.0f);
        instance.setUpperRightX(30.0f);
        instance.setUpperRightY(20.0f);
        // Method calls:
        GeneralPath path = instance.toGeneralPath();
        PathIterator pathIterator = path.getPathIterator(null);
        float[] coords = new float[6];
        // Assertions:
        assertNotNull(path);
        assertEquals(PathIterator.SEG_MOVETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(40.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(30.0f, coords[0], 0.001f);
        assertEquals(40.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(30.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_CLOSE, pathIterator.currentSegment(coords));
        pathIterator.next();
        assertTrue(pathIterator.isDone());
    }

    @Test
    void toGeneralPath_pointRectangle() throws Exception {
        // Setup:
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(10.0f);
        instance.setLowerLeftY(20.0f);
        instance.setUpperRightX(10.0f);
        instance.setUpperRightY(20.0f);
        // Method calls:
        GeneralPath path = instance.toGeneralPath();
        PathIterator pathIterator = path.getPathIterator(null);
        float[] coords = new float[6];
        // Assertions:
        assertNotNull(path);
        assertEquals(PathIterator.SEG_MOVETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_CLOSE, pathIterator.currentSegment(coords));
        pathIterator.next();
        assertTrue(pathIterator.isDone());
    }

    @Test
    void toGeneralPath_zeroWidthRectangle() throws Exception {
        // Setup:
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(10.0f);
        instance.setLowerLeftY(20.0f);
        instance.setUpperRightX(10.0f);
        instance.setUpperRightY(40.0f);
        // Method calls:
        GeneralPath path = instance.toGeneralPath();
        PathIterator pathIterator = path.getPathIterator(null);
        float[] coords = new float[6];
        // Assertions:
        assertNotNull(path);
        assertEquals(PathIterator.SEG_MOVETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(40.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(40.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_CLOSE, pathIterator.currentSegment(coords));
        pathIterator.next();
        assertTrue(pathIterator.isDone());
    }

    @Test
    void toGeneralPath_zeroHeightRectangle() throws Exception {
        // Setup:
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(10.0f);
        instance.setLowerLeftY(20.0f);
        instance.setUpperRightX(30.0f);
        instance.setUpperRightY(20.0f);
        // Method calls:
        GeneralPath path = instance.toGeneralPath();
        PathIterator pathIterator = path.getPathIterator(null);
        float[] coords = new float[6];
        // Assertions:
        assertNotNull(path);
        assertEquals(PathIterator.SEG_MOVETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(30.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(30.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_LINETO, pathIterator.currentSegment(coords));
        assertEquals(10.0f, coords[0], 0.001f);
        assertEquals(20.0f, coords[1], 0.001f);
        pathIterator.next();
        assertEquals(PathIterator.SEG_CLOSE, pathIterator.currentSegment(coords));
        pathIterator.next();
        assertTrue(pathIterator.isDone());
    }
}