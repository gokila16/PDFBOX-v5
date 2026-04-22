package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Point;
import java.awt.geom.Point2D;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ShadedTriangle_calcColor_Test {

    private final Receiver receiver = new Receiver(); // Assuming Receiver is the class containing calcColor method
    private final float[][] color = {
        {1.0f, 0.0f, 0.0f}, // Color 1
        {0.0f, 1.0f, 0.0f}, // Color 2
        {0.0f, 0.0f, 1.0f}  // Color 3
    };
    
    @Test
    public void testCalcColorDegree1() throws Exception {
        Point2D p = new Point2D.Double(0.0, 0.0);
        receiver.setDegree(1);
        receiver.setColor(color);
        float[] expectedColorArray = {0.3333f, 0.3333f, 0.3333f}; // Expected average color
        float[] resultColorArray = receiver.calcColor(p);
        Assertions.assertArrayEquals(expectedColorArray, resultColorArray, 0.0001f);
    }

    @Test
    public void testCalcColorDegree2() throws Exception {
        Point2D p = new Point2D.Double(1.0, 1.0);
        receiver.setDegree(2);
        Point point = new Point(); // Create a Point object
        receiver.setLine(new Line(point, point, new float[]{}, new float[]{})); // Assuming Line constructor requires these parameters
        float[] expectedColorArray = {0.5f, 0.5f, 0.5f}; // Expected color from line
        float[] resultColorArray = receiver.calcColor(p);
        Assertions.assertArrayEquals(expectedColorArray, resultColorArray, 0.0001f);
    }

    @Test
    public void testCalcColorWithNullPoint() throws Exception {
        Point2D p = null;
        Assertions.assertThrows(NullPointerException.class, () -> receiver.calcColor(p));
    }
}