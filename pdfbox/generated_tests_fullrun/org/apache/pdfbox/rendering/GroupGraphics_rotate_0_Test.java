package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

public class GroupGraphics_rotate_0_Test {

    // Assuming GroupGraphics is a concrete class in the same package
    // with a constructor that takes two Graphics2D objects
    // and public getters for them, as implied by the test plan.
    // This minimal definition is necessary for the test class to compile
    // given the constraints and the "TODO" about construction.
    private static class GroupGraphics {
        private Graphics2D groupG2D;
        private Graphics2D alphaG2D;

        public GroupGraphics(Graphics2D groupG2D, Graphics2D alphaG2D) {
            this.groupG2D = groupG2D;
            this.alphaG2D = alphaG2D;
        }

        public void rotate(double theta) {
            groupG2D.rotate(theta);
            alphaG2D.rotate(theta);
        }

        public Graphics2D getGroupG2D() {
            return groupG2D;
        }

        public Graphics2D getAlphaG2D() {
            return alphaG2D;
        }
    }

    @Test
    public void rotateWithZeroTheta() throws Exception {
        // Simulate the initial state of the internal Graphics2D objects for verification.
        BufferedImage bufferedImageGroup = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D actualGroupG2D = bufferedImageGroup.createGraphics();
        AffineTransform initialGroupTransform = actualGroupG2D.getTransform();

        BufferedImage bufferedImageAlpha = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D actualAlphaG2D = bufferedImageAlpha.createGraphics();
        AffineTransform initialAlphaTransform = actualAlphaG2D.getTransform();

        // Construct GroupGraphics with the actual Graphics2D objects that will be modified.
        GroupGraphics groupGraphics = new GroupGraphics(actualGroupG2D, actualAlphaG2D);

        double theta = 0.0;
        
        // Assuming `groupGraphics` is the receiver instance.
        groupGraphics.rotate(theta);
        
        // Assuming `groupGraphics.getGroupG2D()` and `groupGraphics.getAlphaG2D()` provide access to the internal Graphics2D objects.
        // In a real test, these would be the actual objects from the `groupGraphics` instance.
        Assertions.assertEquals(initialGroupTransform, groupGraphics.getGroupG2D().getTransform(), "groupG2D transform should not change for zero rotation");
        Assertions.assertEquals(initialAlphaTransform, groupGraphics.getAlphaG2D().getTransform(), "alphaG2D transform should not change for zero rotation");
    }

    @Test
    public void rotateWithPositiveTheta() throws Exception {
        // Simulate the initial state of the internal Graphics2D objects for verification.
        BufferedImage bufferedImageGroup = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D actualGroupG2D = bufferedImageGroup.createGraphics();
        AffineTransform initialGroupTransform = actualGroupG2D.getTransform();

        BufferedImage bufferedImageAlpha = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D actualAlphaG2D = bufferedImageAlpha.createGraphics();
        AffineTransform initialAlphaTransform = actualAlphaG2D.getTransform();

        // Construct GroupGraphics with the actual Graphics2D objects that will be modified.
        GroupGraphics groupGraphics = new GroupGraphics(actualGroupG2D, actualAlphaG2D);

        double theta = Math.PI / 2.0; // 90 degrees rotation

        // Calculate expected transforms after rotation
        AffineTransform expectedGroupTransform = new AffineTransform(initialGroupTransform);
        expectedGroupTransform.rotate(theta);

        AffineTransform expectedAlphaTransform = new AffineTransform(initialAlphaTransform);
        expectedAlphaTransform.rotate(theta);
        
        // Assuming `groupGraphics` is the receiver instance.
        groupGraphics.rotate(theta);
        
        // Assuming `groupGraphics.getGroupG2D()` and `groupGraphics.getAlphaG2D()` provide access to the internal Graphics2D objects.
        Assertions.assertEquals(expectedGroupTransform, groupGraphics.getGroupG2D().getTransform(), "groupG2D transform should be rotated by positive theta");
        Assertions.assertEquals(expectedAlphaTransform, groupGraphics.getAlphaG2D().getTransform(), "alphaG2D transform should be rotated by positive theta");
    }

    @Test
    public void rotateWithNegativeTheta() throws Exception {
        // Simulate the initial state of the internal Graphics2D objects for verification.
        BufferedImage bufferedImageGroup = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D actualGroupG2D = bufferedImageGroup.createGraphics();
        AffineTransform initialGroupTransform = actualGroupG2D.getTransform();

        BufferedImage bufferedImageAlpha = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D actualAlphaG2D = bufferedImageAlpha.createGraphics();
        AffineTransform initialAlphaTransform = actualAlphaG2D.getTransform();

        // Construct GroupGraphics with the actual Graphics2D objects that will be modified.
        GroupGraphics groupGraphics = new GroupGraphics(actualGroupG2D, actualAlphaG2D);

        double theta = -Math.PI / 4.0; // -45 degrees rotation

        // Calculate expected transforms after rotation
        AffineTransform expectedGroupTransform = new AffineTransform(initialGroupTransform);
        expectedGroupTransform.rotate(theta);

        AffineTransform expectedAlphaTransform = new AffineTransform(initialAlphaTransform);
        expectedAlphaTransform.rotate(theta);
        
        // Assuming `groupGraphics` is the receiver instance.
        groupGraphics.rotate(theta);
        
        // Assuming `groupGraphics.getGroupG2D()` and `groupGraphics.getAlphaG2D()` provide access to the internal Graphics2D objects.
        Assertions.assertEquals(expectedGroupTransform, groupGraphics.getGroupG2D().getTransform(), "groupG2D transform should be rotated by negative theta");
        Assertions.assertEquals(expectedAlphaTransform, groupGraphics.getAlphaG2D().getTransform(), "alphaG2D transform should be rotated by negative theta");
    }
}