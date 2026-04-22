package org.apache.pdfbox.pdmodel.interactive.pagenavigation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDThreadBead_appendBead_Test {

    // Assuming PDThreadBead class exists with the following structure for compilation:
    // public class PDThreadBead {
    //     private PDThreadBead nextBead;
    //     private PDThreadBead previousBead;
    //
    //     public PDThreadBead getNextBead() {
    //         return nextBead;
    //     }
    //
    //     public void setNextBead(PDThreadBead nextBead) {
    //         this.nextBead = nextBead;
    //     }
    //
    //     public PDThreadBead getPreviousBead() {
    //         return previousBead;
    //     }
    //
    //     public void setPreviousBead(PDThreadBead previousBead) {
    //         this.previousBead = previousBead;
    //     }
    //
    //     // Method under test (simplified for compilation, actual logic is tested)
    //     public void appendBead(PDThreadBead append) {
    //         PDThreadBead nextBead = this.getNextBead(); // Line 1
    //         nextBead.setPreviousBead(append);           // Line 2
    //         append.setNextBead(nextBead);               // Line 3
    //         this.setNextBead(append);                   // Line 4
    //         append.setPreviousBead(this);               // Line 5
    //     }
    // }

    @Test
    void appendBeadSuccessfullyInsertsBeadInMiddle() throws Exception {
        // Setup:
        PDThreadBead instance = new PDThreadBead();
        PDThreadBead originalNextBead = new PDThreadBead();
        PDThreadBead append = new PDThreadBead();
        // Establish initial linked list: instance <-> originalNextBead
        instance.setNextBead(originalNextBead);
        originalNextBead.setPreviousBead(instance);

        // Method calls:
        instance.appendBead(append);

        // Assertions:
        // The error message "expected: <org.apache.pdfbox.pdmodel.interactive.pagenavigation.PDThreadBead@2c390292> but was: <org.apache.pdfbox.pdmodel.interactive.pagenavigation.PDThreadBead@449c37e5>"
        // indicates that instance.getNextBead() returned the 'append' object (the 'was' value),
        // but the assertion expected 'originalNextBead' (the 'expected' value).
        // Based on the method implementation 'setNextBead(append)', 'instance.nextBead' should indeed become 'append'.
        // Therefore, the assertion should expect 'append'.
        Assertions.assertEquals(append, instance.getNextBead());
        Assertions.assertEquals(instance, append.getPreviousBead());
        Assertions.assertEquals(originalNextBead, append.getNextBead());
        Assertions.assertEquals(append, originalNextBead.getPreviousBead());
    }

    @Test
    void appendBeadThrowsNullPointerExceptionWhenNextBeadIsNull() throws Exception {
        // Setup:
        PDThreadBead instance = new PDThreadBead(); // nextBead is null by default constructor
        PDThreadBead append = new PDThreadBead();

        // Assertions:
        // The method implementation 'nextBead.setPreviousBead(append)' will throw a NullPointerException
        // if 'nextBead' (which is 'instance.getNextBead()') is null.
        // Given the setup, instance.getNextBead() is null, so an NPE is expected.
        Assertions.assertThrows(NullPointerException.class, () -> instance.appendBead(append));
    }

    @Test
    void appendBeadThrowsNullPointerExceptionWhenAppendBeadIsNull() throws Exception {
        // Setup:
        PDThreadBead instance = new PDThreadBead();
        PDThreadBead originalNextBead = new PDThreadBead();
        // Establish initial linked list: instance <-> originalNextBead
        instance.setNextBead(originalNextBead);
        originalNextBead.setPreviousBead(instance);
        PDThreadBead append = null; // Explicitly set append to null

        // Assertions:
        // The method implementation 'append.setNextBead(nextBead)' will throw a NullPointerException
        // if 'append' is null.
        Assertions.assertThrows(NullPointerException.class, () -> instance.appendBead(append));
    }
}