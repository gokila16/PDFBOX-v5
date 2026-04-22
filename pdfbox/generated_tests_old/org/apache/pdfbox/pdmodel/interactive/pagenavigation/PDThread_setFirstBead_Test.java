package org.apache.pdfbox.pdmodel.interactive.pagenavigation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDThread_setFirstBead_Test {

    private PDThread pdThread;
    private PDThreadBead bead;

    @BeforeEach
    void setUp() {
        pdThread = new PDThread();
        bead = new PDThreadBead();
    }

    @Test
    void testSetFirstBead_WithValidBead() {
        // Arrange
        bead.setThread(null); // Ensure bead's thread is initially null

        // Act
        pdThread.setFirstBead(bead);

        // Assert
        // Check if the bead's thread is set to the current PDThread instance
        assertEquals(pdThread, bead.getThread(), "The bead's thread should be set to the current PDThread instance.");
    }

    @Test
    void testSetFirstBead_WithNullBead() {
        // Act
        pdThread.setFirstBead(null);

        // Assert
        // Since we are setting bead to null, we need to check if bead's thread is still null
        assertNull(bead.getThread(), "The bead's thread should remain null when a null bead is set.");
    }
}