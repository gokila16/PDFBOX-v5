package org.apache.pdfbox.rendering;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GroupGraphics_drawImage_5_Test {

    private GroupGraphics groupGraphics;
    private Image mockImage;
    private ImageObserver mockObserver;
    private BufferedImage mockBufferedImage;
    private Graphics2D mockGraphics2D;

    @BeforeEach
    void setUp() {
        // Create a valid BufferedImage with non-zero dimensions
        mockBufferedImage = new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB);
        mockGraphics2D = mock(Graphics2D.class);
        
        // Initialize GroupGraphics with the valid BufferedImage
        groupGraphics = new GroupGraphics(mockBufferedImage, mockGraphics2D);
        
        mockImage = mock(Image.class);
        mockObserver = mock(ImageObserver.class);
    }

    @Test
    void testDrawImage_withValidParameters_shouldReturnTrue() {
        // Arrange
        int destinationX1 = 0;
        int destinationY1 = 0;
        int destinationX2 = 100;
        int destinationY2 = 100;
        int sourceX1 = 0;
        int sourceY1 = 0;
        int sourceX2 = 100;
        int sourceY2 = 100;

        // Act
        boolean result = groupGraphics.drawImage(mockImage, destinationX1, destinationY1, 
                                                  destinationX2, destinationY2, 
                                                  sourceX1, sourceY1, 
                                                  sourceX2, sourceY2, 
                                                  mockObserver);

        // Assert
        assertTrue(result, "The drawImage method should return true when called with valid parameters.");
    }

    @Test
    void testDrawImage_withNullImage_shouldReturnFalse() {
        // Arrange
        int destinationX1 = 0;
        int destinationY1 = 0;
        int destinationX2 = 100;
        int destinationY2 = 100;
        int sourceX1 = 0;
        int sourceY1 = 0;
        int sourceX2 = 100;
        int sourceY2 = 100;

        // Act
        boolean result = groupGraphics.drawImage(null, destinationX1, destinationY1, 
                                                  destinationX2, destinationY2, 
                                                  sourceX1, sourceY1, 
                                                  sourceX2, sourceY2, 
                                                  mockObserver);

        // Assert
        assertTrue(!result, "The drawImage method should return false when the image is null.");
    }
}