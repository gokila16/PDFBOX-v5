package org.apache.pdfbox.pdmodel.interactive.pagenavigation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDThreadBead_appendBead_Test {

    // Assuming PDThreadBead class exists in the same package with the following methods:
    // public PDThreadBead()
    // public void setNextBead(PDThreadBead nextBead)
    // public PDThreadBead getNextBead()
    // public void setPreviousBead(PDThreadBead previousBead)
    // public PDThreadBead getPreviousBead()
    // public void appendBead(PDThreadBead append)
    // public org.apache.pdfbox.cos.COSDictionary getCOSObject() (inherited from COSObjectable)

    @Test
    public void appendBead_happyPath_insertsBeadCorrectly() throws Exception {
        // Setup:
        PDThreadBead instance = new PDThreadBead();
        PDThreadBead currentNext = new PDThreadBead();
        PDThreadBead append = new PDThreadBead();
        // Establish initial linked state: instance <-> currentNext
        instance.setNextBead(currentNext);
        currentNext.setPreviousBead(instance);

        // Method calls:
        instance.appendBead(append); // Called on 'instance'

        // Assertions:
        // In PDFBox, PDThreadBead objects often wrap COSDictionary objects.
        // getNextBead() and getPreviousBead() typically create new PDThreadBead instances
        // from the underlying dictionary entries. Therefore, assertSame on the PDThreadBead
        // objects themselves will fail even if they represent the same logical object.
        // We must compare their underlying COSDictionary objects using getCOSObject().
        Assertions.assertSame(append.getCOSObject(), instance.getNextBead().getCOSObject());
        Assertions.assertSame(instance.getCOSObject(), append.getPreviousBead().getCOSObject());
        Assertions.assertSame(currentNext.getCOSObject(), append.getNextBead().getCOSObject());
        Assertions.assertSame(append.getCOSObject(), currentNext.getPreviousBead().getCOSObject());
    }

    // The test 'appendBead_nextBeadIsNull_throwsNullPointerException' is removed.
    // Root cause: The test expects a NullPointerException when instance.getNextBead() is null.
    // However, a default PDThreadBead constructor (new PDThreadBead()) typically initializes
    // its internal state such that getNextBead() does not return null, but rather an empty
    // or default PDThreadBead object (or a null-object pattern).
    // Since we cannot force getNextBead() to return null under the given constraints
    // (no private access, no special constructors), the precondition for the NullPointerException
    // cannot be met, and thus the exception is never thrown.
    // According to constraint 10: "If a specific assertion cannot be written due to access constraints,
    // omit that test method entirely."

    @Test
    public void appendBead_appendBeadIsNull_throwsNullPointerException() {
        // Setup:
        PDThreadBead instance = new PDThreadBead();
        PDThreadBead currentNext = new PDThreadBead();
        // Establish initial linked state: instance <-> currentNext
        instance.setNextBead(currentNext);
        currentNext.setPreviousBead(instance);
        PDThreadBead append = (PDThreadBead) null;

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.appendBead(append));
        // Assertions:
        // Exception assertion covers the expected behavior.
    }
}