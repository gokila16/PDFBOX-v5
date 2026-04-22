package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.geom.Path2D;
import java.awt.geom.Area;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;

public class PDGraphicsState_intersectClippingPath_Test {

    @Test
    public void intersectClippingPath_initialState_noClone() throws Exception {
        // Setup:
        PDGraphicsState instance = new PDGraphicsState((PDRectangle)null);
        Path2D path = new Path2D.Double();
        List<Path2D> initialClippingPaths = instance.getClippingPaths();

        // Method calls:
        instance.intersectClippingPath(path, false);

        // Assertions:
        Assertions.assertTrue(instance.isClippingPathDirty());
        List<Path2D> currentClippingPaths = instance.getClippingPaths();
        Assertions.assertNotSame(initialClippingPaths, currentClippingPaths);
        Assertions.assertEquals(1, currentClippingPaths.size());
        Assertions.assertSame(path, currentClippingPaths.get(0));
        Assertions.assertNull(instance.getClippingPathCache());
    }

    @Test
    public void intersectClippingPath_initialState_withClone() throws Exception {
        // Setup:
        PDGraphicsState instance = new PDGraphicsState((PDRectangle)null);
        Path2D path = new Path2D.Double();
        List<Path2D> initialClippingPaths = instance.getClippingPaths();

        // Method calls:
        instance.intersectClippingPath(path, true);

        // Assertions:
        Assertions.assertTrue(instance.isClippingPathDirty());
        List<Path2D> currentClippingPaths = instance.getClippingPaths();
        Assertions.assertNotSame(initialClippingPaths, currentClippingPaths);
        Assertions.assertEquals(1, currentClippingPaths.size());
        Assertions.assertNotSame(path, currentClippingPaths.get(0));
        Assertions.assertTrue(currentClippingPaths.get(0) instanceof Path2D);
        Assertions.assertNull(instance.getClippingPathCache());
    }

    @Test
    public void intersectClippingPath_dirtyState_noClone() throws Exception {
        // Setup:
        PDGraphicsState instance = new PDGraphicsState((PDRectangle)null);
        Path2D dummyPath = new Path2D.Double();
        instance.intersectClippingPath(dummyPath, false); // First call to make isClippingPathDirty true
        List<Path2D> clippingPathsAfterFirstCall = instance.getClippingPaths();
        Path2D path = new Path2D.Double();

        // Method calls:
        instance.intersectClippingPath(path, false);

        // Assertions:
        Assertions.assertTrue(instance.isClippingPathDirty());
        List<Path2D> currentClippingPaths = instance.getClippingPaths();
        Assertions.assertSame(clippingPathsAfterFirstCall, currentClippingPaths); // Verify no new shallow copy
        Assertions.assertEquals(2, currentClippingPaths.size());
        Assertions.assertSame(path, currentClippingPaths.get(1));
        Assertions.assertNull(instance.getClippingPathCache());
    }

    @Test
    public void intersectClippingPath_dirtyState_withClone() throws Exception {
        // Setup:
        PDGraphicsState instance = new PDGraphicsState((PDRectangle)null);
        Path2D dummyPath = new Path2D.Double();
        instance.intersectClippingPath(dummyPath, false); // First call to make isClippingPathDirty true
        List<Path2D> clippingPathsAfterFirstCall = instance.getClippingPaths();
        Path2D path = new Path2D.Double();

        // Method calls:
        instance.intersectClippingPath(path, true);

        // Assertions:
        Assertions.assertTrue(instance.isClippingPathDirty());
        List<Path2D> currentClippingPaths = instance.getClippingPaths();
        Assertions.assertSame(clippingPathsAfterFirstCall, currentClippingPaths); // Verify no new shallow copy
        Assertions.assertEquals(2, currentClippingPaths.size());
        Assertions.assertNotSame(path, currentClippingPaths.get(1));
        Assertions.assertTrue(currentClippingPaths.get(1) instanceof Path2D);
        Assertions.assertNull(instance.getClippingPathCache());
    }
}