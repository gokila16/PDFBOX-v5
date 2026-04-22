package org.apache.pdfbox.pdmodel.interactive.pagenavigation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDThreadBead {
    private PDThreadBead nextBead;
    private PDThreadBead previousBead;

    public void appendBead(PDThreadBead append) {
        this.nextBead = append;
        append.previousBead = this;
    }

    public PDThreadBead getNextBead() {
        return nextBead;
    }

    public PDThreadBead getPreviousBead() {
        return previousBead;
    }
}

class PDThreadBead_appendBead_Test {

    private PDThreadBead firstBead;
    private PDThreadBead secondBead;

    @BeforeEach
    void setUp() {
        firstBead = new PDThreadBead();
        secondBead = new PDThreadBead();
    }

    @Test
    void testAppendBead() {
        // Append the second bead after the first bead
        firstBead.appendBead(secondBead);

        // Verify that the next bead of the first bead is the second bead
        assertEquals(secondBead, firstBead.getNextBead(), "The next bead of the first bead should be the second bead.");

        // Verify that the previous bead of the second bead is the first bead
        assertEquals(firstBead, secondBead.getPreviousBead(), "The previous bead of the second bead should be the first bead.");

        // Verify that the previous bead of the first bead is null (since it's the first bead)
        assertEquals(null, firstBead.getPreviousBead(), "The previous bead of the first bead should be null.");

        // Verify that the next bead of the second bead is null (since it's the last bead)
        assertEquals(null, secondBead.getNextBead(), "The next bead of the second bead should be null.");
    }
}