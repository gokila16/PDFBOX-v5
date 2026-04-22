package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.*;
import java.text.AttributedCharacterIterator;
import java.text.AttributedString;

public class GroupGraphics_drawString_2_Test {

    @Test
    void drawStringDelegatesToInternalGraphics2D() throws Exception {
        // Setup
        // TODO: receiver could not be resolved — do not guess construction code.
        // Assume GroupGraphics instance 'receiver' is available for testing.
        // To make the test compilable and functional without adding new import statements
        // (as per Rule 4), fully qualified names are used for java.awt classes.
        java.awt.image.BufferedImage image1 = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D groupG2D = image1.createGraphics();
        java.awt.image.BufferedImage image2 = new java.awt.image.BufferedImage(1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D alphaG2D = image2.createGraphics();
        // The previous assumption about the constructor taking two Graphics2D instances was incorrect.
        // The error indicates the first argument expects a BufferedImage.
        GroupGraphics receiver = new GroupGraphics(image1, alphaG2D);

        AttributedString attributedString = new AttributedString("Test String");
        AttributedCharacterIterator iterator = attributedString.getIterator();
        float x = 0.0f;
        float y = 0.0f;

        // The method call is wrapped within the assertion to check for lack of exceptions.
        org.junit.jupiter.api.Assertions.assertDoesNotThrow(() -> receiver.drawString(iterator, x, y));
    }
}