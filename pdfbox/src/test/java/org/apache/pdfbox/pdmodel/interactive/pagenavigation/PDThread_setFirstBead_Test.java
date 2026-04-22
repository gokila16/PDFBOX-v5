package org.apache.pdfbox.pdmodel.interactive.pagenavigation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDThreadBead;
import org.apache.pdfbox.pdmodel.PDThread;

public class PDThread_setFirstBead_Test {

    @Test
    void setFirstBead_withNonNullBead_doesNotThrowException() throws Exception {
        // Setup:
        PDThread instance = new PDThread();
        PDThreadBead bead = new PDThreadBead();

        // Assertions: Assertions.assertDoesNotThrow(() -> instance.setFirstBead(bead));
        Assertions.assertDoesNotThrow(() -> instance.setFirstBead(bead));
    }

    @Test
    void setFirstBead_withNullBead_doesNotThrowException() throws Exception {
        // Setup:
        PDThread instance = new PDThread();
        PDThreadBead bead = (PDThreadBead) null;

        // Assertions: Assertions.assertDoesNotThrow(() -> instance.setFirstBead(bead));
        Assertions.assertDoesNotThrow(() -> instance.setFirstBead(bead));
    }
}