package org.apache.pdfbox.pdmodel.graphics.state;

import java.awt.geom.Path2D;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDGraphicsState_intersectClippingPath_Test {

    @Test
    void happyPathTest() throws Exception {
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null);
        Path2D path = new Path2D.Double();
        boolean clonePath = false;
        // Accessing the method through reflection since it's private
        java.lang.reflect.Method method = PDGraphicsState.class.getDeclaredMethod("intersectClippingPath", Path2D.class, boolean.class);
        method.setAccessible(true);
        method.invoke(instance, path, clonePath);
        Assertions.assertEquals(1, instance.clippingPaths.size(), "Clipping paths should contain one path.");
    }

    @Test
    void happyPathWithCloningTest() throws Exception {
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null);
        Path2D path = new Path2D.Double();
        boolean clonePath = true;
        // Accessing the method through reflection since it's private
        java.lang.reflect.Method method = PDGraphicsState.class.getDeclaredMethod("intersectClippingPath", Path2D.class, boolean.class);
        method.setAccessible(true);
        method.invoke(instance, path, clonePath);
        Assertions.assertEquals(1, instance.clippingPaths.size(), "Clipping paths should contain one cloned path.");
    }

    @Test
    void edgeCaseTestWhenClippingPathIsDirty() throws Exception {
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null);
        Path2D path = new Path2D.Double();
        boolean clonePath = false;
        instance.isClippingPathDirty = true;
        // Accessing the method through reflection since it's private
        java.lang.reflect.Method method = PDGraphicsState.class.getDeclaredMethod("intersectClippingPath", Path2D.class, boolean.class);
        method.setAccessible(true);
        method.invoke(instance, path, clonePath);
        Assertions.assertEquals(1, instance.clippingPaths.size(), "Clipping paths should contain one path even when dirty.");
    }
}