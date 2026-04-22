package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class GroupGraphics_drawImage_1_Test {

    @Test
    void testDrawImageSuccessfullyDrawsImage() {
        // Arrange
        BufferedImage bufferedImage = new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics2D = Mockito.mock(Graphics2D.class);
        GroupGraphics groupGraphics = new GroupGraphics(bufferedImage, graphics2D); // Assuming this is the correct constructor

        Image mockImage = Mockito.mock(Image.class);
        ImageObserver mockObserver = Mockito.mock(ImageObserver.class);
        int xPosition = 100;
        int yPosition = 150;

        // Set up the mock to return true when drawImage is called
        when(graphics2D.drawImage(mockImage, xPosition, yPosition, mockObserver)).thenReturn(true);

        // Act
        boolean result = groupGraphics.drawImage(mockImage, xPosition, yPosition, mockObserver);

        // Assert
        assertTrue(result, "The drawImage method should return true when the image is drawn successfully.");
        
        // Verify that the drawImage method was called on the graphics context
        verify(graphics2D).drawImage(mockImage, xPosition, yPosition, mockObserver);
    }
}