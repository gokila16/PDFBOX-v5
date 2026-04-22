package org.apache.pdfbox.pdmodel.graphics.state;

import java.awt.geom.Area;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Assertions.assertSame;
import org.junit.jupiter.api.Test;

// Assuming PDGraphicsState and PDRectangle classes are available on the classpath
// and that intersectClippingPath and getCurrentClippingPath are accessible (e.g., package-private)
// as per the test plan's method calls.

public class PDGraphicsState_intersectClippingPath_Test {

    @Test
    public void intersectClippingPathWithOriginalPathWhenFirstCall() throws Exception {
        // Setup:
        PDGraphicsState instance = new PDGraphicsState(/* PDRectangle */null);
        Path2D path = new Path2D.Double();
        path.append(new Rectangle2D.Double(0, 0, 100, 100), false);
        boolean clonePath = false;

        // Method calls:
        instance.intersectClippingPath(path, clonePath);
        path.reset();
        path.append(new Rectangle2D.Double(50, 50, 100, 100), false);
        Area resultArea1 = instance.getCurrentClippingPath();
        Area resultArea2 = instance.getCurrentClippingPath();

        // Assertions:
        Area expectedArea = new Area(new Rectangle2D.Double(50, 50, 100, 100));
        assertEquals(expectedArea, resultArea1);
        assertSame(resultArea1, resultArea2);
    }

    @Test
    public void intersectClippingPathWithClonedPathWhenFirstCall() throws Exception {
        // Setup:
        PDGraphicsState instance = new PDGraphicsState(/* PDRectangle */null);
        Path2D path = new Path2D.Double();
        path.append(new Rectangle2D.Double(0, 0, 100, 100), false);
        boolean clonePath = true;

        // Method calls:
        instance.intersectClippingPath(path, clonePath);
        path.reset();
        path.append(new Rectangle2D.Double(50, 50, 100, 100), false);
        Area resultArea1 = instance.getCurrentClippingPath();
        Area resultArea2 = instance.getCurrentClippingPath();

        // Assertions:
        Area expectedArea = new Area(new Rectangle2D.Double(0, 0, 100, 100));
        assertEquals(expectedArea, resultArea1);
        assertSame(resultArea1, resultArea2);
    }

    @Test
    public void intersectClippingPathWithOriginalPathWhenSubsequentCall() throws Exception {
        // Setup:
        PDGraphicsState instance = new PDGraphicsState(/* PDRectangle */null);
        Path2D initialPath = new Path2D.Double();
        initialPath.append(new Rectangle2D.Double(0, 0, 100, 100), false);
        instance.intersectClippingPath(initialPath, false); // First call to make isClippingPathDirty = true
        instance.getCurrentClippingPath(); // Populate cache
        Path2D path = new Path2D.Double();
        path.append(new Rectangle2D.Double(50, 50, 100, 100), false);
        boolean clonePath = false;

        // Method calls:
        instance.intersectClippingPath(path, clonePath);
        path.reset();
        path.append(new Rectangle2D.Double(25, 25, 75, 75), false);
        Area resultArea1 = instance.getCurrentClippingPath();
        Area resultArea2 = instance.getCurrentClippingPath();

        // Assertions:
        Area expectedArea = new Area(new Rectangle2D.Double(0, 0, 100, 100));
        expectedArea.intersect(new Area(new Rectangle2D.Double(25, 25, 75, 75)));
        assertEquals(expectedArea, resultArea1);
        assertSame(resultArea1, resultArea2);
    }

    @Test
    public void intersectClippingPathWithClonedPathWhenSubsequentCall() throws Exception {
        // Setup:
        PDGraphicsState instance = new PDGraphicsState(/* PDRectangle */null);
        Path2D initialPath = new Path2D.Double();
        initialPath.append(new Rectangle2D.Double(0, 0, 100, 100), false);
        instance.intersectClippingPath(initialPath, false); // First call to make isClippingPathDirty = true
        instance.getCurrentClippingPath(); // Populate cache
        Path2D path = new Path2D.Double();
        path.append(new Rectangle2D.Double(50, 50, 100, 100), false);
        boolean clonePath = true;

        // Method calls:
        instance.intersectClippingPath(path, clonePath);
        path.reset();
        path.append(new Rectangle2D.Double(25, 25, 75, 75), false);
        Area resultArea1 = instance.getCurrentClippingPath();
        Area resultArea2 = instance.getCurrentClippingPath();

        // Assertions:
        Area expectedArea = new Area(new Rectangle2D.Double(0, 0, 100, 100));
        expectedArea.intersect(new Area(new Rectangle2D.Double(50, 50, 100, 100)));
        assertEquals(expectedArea, resultArea1);
        assertSame(resultArea1, resultArea2);
    }
}