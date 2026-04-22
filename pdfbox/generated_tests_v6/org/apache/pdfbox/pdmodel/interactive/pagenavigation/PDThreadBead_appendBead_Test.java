package org.apache.pdfbox.pdmodel.interactive.pagenavigation;

import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PDThreadBead_appendBead_Test {

    @Test
    void appendBeadHappyPath() throws Exception {
        PDThreadBead instance = new PDThreadBead();
        PDThreadBead append = new PDThreadBead();
        PDThreadBead nextBead = instance.getNextBead();
        if (nextBead != null) {
            nextBead.setPreviousBead(append);
            append.setNextBead(nextBead);
        }
        instance.setNextBead(append);
        append.setPreviousBead(instance);

        assertEquals(append, instance.getNextBead());
        assertEquals(instance, append.getPreviousBead());
        assertEquals(nextBead, append.getNextBead());
        assertEquals(append, nextBead.getPreviousBead());
    }

    @Test
    void appendBeadNullInput() throws Exception {
        PDThreadBead instance = new PDThreadBead();
        PDThreadBead append = null; // Create a null PDThreadBead append
        assertThrows(NullPointerException.class, () -> instance.appendBead(append));
    }
}