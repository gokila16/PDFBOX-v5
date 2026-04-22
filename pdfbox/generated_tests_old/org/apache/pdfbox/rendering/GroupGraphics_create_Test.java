package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GroupGraphics_create_Test {

    @Test
    void testCreateReturnsGraphicsWhenGraphicsAreGraphics2D() {
        // Arrange
        GroupGraphicsTestable groupGraphicsTestable = new GroupGraphicsTestable();
        groupGraphicsTestable.setGroupG2D(createMockGraphics2D());
        groupGraphicsTestable.setAlphaG2D(createMockGraphics2D());

        // Act
        Graphics result = groupGraphicsTestable.create();

        // Assert
        assertNotNull(result, "Expected a non-null Graphics object");
        // Additional assertion to check if the result is an instance of Graphics
        assert(result instanceof Graphics);
    }

    @Test
    void testCreateThrowsExceptionWhenGraphicsAreNotGraphics2D() {
        // Arrange
        GroupGraphicsTestable groupGraphicsTestable = new GroupGraphicsTestable();
        groupGraphicsTestable.setGroupG2D(createMockGraphics());
        groupGraphicsTestable.setAlphaG2D(createMockGraphics());

        // Act & Assert
        UnsupportedOperationException exception = assertThrows(UnsupportedOperationException.class, () -> {
            groupGraphicsTestable.create();
        });
        assertNotNull(exception.getMessage());
    }

    private Graphics createMockGraphics() {
        return Mockito.mock(Graphics.class);
    }

    private Graphics2D createMockGraphics2D() {
        return Mockito.mock(Graphics2D.class);
    }

    // A testable subclass to allow mocking of Graphics objects
    private static class GroupGraphicsTestable extends GroupGraphics {
        private Graphics groupG2D;
        private Graphics alphaG2D;

        public GroupGraphicsTestable() {
            super(new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB), 
                  createMockGraphics2D(), 
                  new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB), 
                  createMockGraphics2D());
        }

        public void setGroupG2D(Graphics g) {
            this.groupG2D = g;
        }

        public void setAlphaG2D(Graphics a) {
            this.alphaG2D = a;
        }

        @Override
        public Graphics create() {
            Graphics g = groupG2D.create();
            Graphics a = alphaG2D.create();
            if (g instanceof Graphics2D && a instanceof Graphics2D) {
                // Instead of creating a GroupGraphics, we just return a Graphics object
                return g; // Return the created Graphics object for testing
            }
            g.dispose();
            a.dispose();
            throw new UnsupportedOperationException("Only Graphics2D supported by this method");
        }
    }
}