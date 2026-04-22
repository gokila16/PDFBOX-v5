package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

class GroupGraphics_drawPolygon_Test {

    @Test
    void drawPolygonWithValidInputsDoesNotThrow() throws Exception {
        // Receiver (declaring class instance):
        //   TODO: receiver could not be resolved — do not guess construction code.
        //   Assuming 'receiver' is an instance of GroupGraphics available in the test context.
        java.awt.image.BufferedImage bufferedImage1 = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D graphics2D_1 = bufferedImage1.createGraphics();
        java.awt.image.BufferedImage bufferedImage2 = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D graphics2D_2 = bufferedImage2.createGraphics();
        GroupGraphics receiver = new GroupGraphics(graphics2D_1, graphics2D_2);
        int[] xPoints = new int[]{10, 20, 30};
        int[] yPoints = new int[]{10, 20, 30};
        int nPoints = 3;
        // Method calls:
        // The actual call will be wrapped in assertDoesNotThrow
        Assertions.assertDoesNotThrow(() -> receiver.drawPolygon(xPoints, yPoints, nPoints));
    }

    @Test
    void drawPolygonWithEmptyArraysAndZeroNPointsDoesNotThrow() throws Exception {
        // Receiver (declaring class instance):
        //   TODO: receiver could not be resolved — do not guess construction code.
        //   Assuming 'receiver' is an instance of GroupGraphics available in the test context.
        java.awt.image.BufferedImage bufferedImage1 = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D graphics2D_1 = bufferedImage1.createGraphics();
        java.awt.image.BufferedImage bufferedImage2 = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D graphics2D_2 = bufferedImage2.createGraphics();
        GroupGraphics receiver = new GroupGraphics(graphics2D_1, graphics2D_2);
        int[] xPoints = new int[0];
        int[] yPoints = new int[0];
        int nPoints = 0;
        // Method calls:
        // The actual call will be wrapped in assertDoesNotThrow
        Assertions.assertDoesNotThrow(() -> receiver.drawPolygon(xPoints, yPoints, nPoints));
    }

    @Test
    void drawPolygonWithNullXPointsThrowsNullPointerException() throws Exception {
        // Receiver (declaring class instance):
        //   TODO: receiver could not be resolved — do not guess construction code.
        //   Assuming 'receiver' is an instance of GroupGraphics available in the test context.
        java.awt.image.BufferedImage bufferedImage1 = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D graphics2D_1 = bufferedImage1.createGraphics();
        java.awt.image.BufferedImage bufferedImage2 = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D graphics2D_2 = bufferedImage2.createGraphics();
        GroupGraphics receiver = new GroupGraphics(graphics2D_1, graphics2D_2);
        int[] xPoints = (int[]) null;
        int[] yPoints = new int[]{4, 5, 6};
        int nPoints = 3;
        // Method calls:
        // The actual call will be wrapped in assertThrows
        Assertions.assertThrows(NullPointerException.class, () -> receiver.drawPolygon(xPoints, yPoints, nPoints));
    }

    @Test
    void drawPolygonWithNullYPointsThrowsNullPointerException() throws Exception {
        // Receiver (declaring class instance):
        //   TODO: receiver could not be resolved — do not guess construction code.
        //   Assuming 'receiver' is an instance of GroupGraphics available in the test context.
        java.awt.image.BufferedImage bufferedImage1 = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D graphics2D_1 = bufferedImage1.createGraphics();
        java.awt.image.BufferedImage bufferedImage2 = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D graphics2D_2 = bufferedImage2.createGraphics();
        GroupGraphics receiver = new GroupGraphics(graphics2D_1, graphics2D_2);
        int[] xPoints = new int[]{1, 2, 3};
        int[] yPoints = (int[]) null;
        int nPoints = 3;
        // Method calls:
        // The actual call will be wrapped in assertThrows
        Assertions.assertThrows(NullPointerException.class, () -> receiver.drawPolygon(xPoints, yPoints, nPoints));
    }

    @Test
    void drawPolygonWithNPointsExceedingArrayLengthThrowsArrayIndexOutOfBoundsException() throws Exception {
        // Receiver (declaring class instance):
        //   TODO: receiver could not be resolved — do not guess construction code.
        //   Assuming 'receiver' is an instance of GroupGraphics available in the test context.
        java.awt.image.BufferedImage bufferedImage1 = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D graphics2D_1 = bufferedImage1.createGraphics();
        java.awt.image.BufferedImage bufferedImage2 = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D graphics2D_2 = bufferedImage2.createGraphics();
        GroupGraphics receiver = new GroupGraphics(graphics2D_1, graphics2D_2);
        int[] xPoints = new int[]{1, 2};
        int[] yPoints = new int[]{1, 2};
        int nPoints = 3;
        // Method calls:
        // The actual call will be wrapped in assertThrows
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, () -> receiver.drawPolygon(xPoints, yPoints, nPoints));
    }

    @Test
    void drawPolygonWithNegativeNPointsDoesNotThrow() throws Exception {
        // Receiver (declaring class instance):
        //   TODO: receiver could not be resolved — do not guess construction code.
        //   Assuming 'receiver' is an instance of GroupGraphics available in the test context.
        java.awt.image.BufferedImage bufferedImage1 = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D graphics2D_1 = bufferedImage1.createGraphics();
        java.awt.image.BufferedImage bufferedImage2 = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D graphics2D_2 = bufferedImage2.createGraphics();
        GroupGraphics receiver = new GroupGraphics(graphics2D_1, graphics2D_2);
        int[] xPoints = new int[]{1, 2, 3};
        int[] yPoints = new int[]{4, 5, 6};
        int nPoints = -1;
        // Method calls:
        // The actual call will be wrapped in assertDoesNotThrow
        Assertions.assertDoesNotThrow(() -> receiver.drawPolygon(xPoints, yPoints, nPoints));
    }
}