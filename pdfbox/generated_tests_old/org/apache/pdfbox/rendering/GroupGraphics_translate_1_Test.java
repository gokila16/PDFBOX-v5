package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.geom.AffineTransform;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GroupGraphics_translate_1_Test {

    private GroupGraphics groupGraphics;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage to obtain a Graphics2D object
        BufferedImage image = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        mockGroupG2D = image.createGraphics();
        mockAlphaG2D = image.createGraphics();
        
        // Initialize GroupGraphics with mocked Graphics2D objects
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testTranslate() {
        // Initial translation values
        double initialTx = 10.0;
        double initialTy = 15.0;

        // Perform translation
        groupGraphics.translate(initialTx, initialTy);

        // Verify that the translation was applied correctly
        AffineTransform expectedTransform = AffineTransform.getTranslateInstance(initialTx, initialTy);
        assertEquals(expectedTransform, mockGroupG2D.getTransform(), "GroupG2D should be translated correctly.");
        assertEquals(expectedTransform, mockAlphaG2D.getTransform(), "AlphaG2D should be translated correctly.");
    }
}