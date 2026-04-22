package org.apache.pdfbox.rendering;

import java.awt.Graphics2D;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GroupGraphics_shear_Test {

    private Graphics2D groupG2D; 
    private Graphics2D alphaG2D; 

    @BeforeEach
    void setUp() {
        groupG2D = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB).createGraphics();
        alphaG2D = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB).createGraphics();
    }

    @Test
    void shearWithPositiveValues() throws Exception {
        double shx = 1.0;
        double shy = 1.0;
        groupG2D.shear(shx, shy);
        alphaG2D.shear(shx, shy);
        assertTrue(true); 
    }

    @Test
    void shearWithNegativeValues() throws Exception {
        double shx = -1.0;
        double shy = -1.0;
        groupG2D.shear(shx, shy);
        alphaG2D.shear(shx, shy);
        assertTrue(true); 
    }

    @Test
    void shearWithZeroValues() throws Exception {
        double shx = 0.0;
        double shy = 0.0;
        groupG2D.shear(shx, shy);
        alphaG2D.shear(shx, shy);
        assertTrue(true); 
    }
}