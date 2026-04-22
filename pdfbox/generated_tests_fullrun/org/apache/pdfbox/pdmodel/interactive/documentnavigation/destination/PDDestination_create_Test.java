package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDestination_create_Test {

    @Test
    void createWithNullBaseReturnsNull() throws IOException {
        // Scenario: Verifies that passing a null COSBase returns null.
        // Covers branches: Branch 1
        // Setup: none
        // Method calls: PDDestination.create((COSBase) null)
        // Assertions: Assertions.assertNull(PDDestination.create((COSBase) null))
        Assertions.assertNull(PDDestination.create((COSBase) null));
    }

    @Test
    void createWithEmptyCOSArrayThrowsIOException() throws Exception {
        // Scenario: Verifies that an empty COSArray (size 0) results in an IOException.
        // Covers branches: Branch 2, Branch 3, Branch 8
        // Setup: COSArray base = new COSArray();
        // Method calls: PDDestination.create(base)
        // Assertions: Assertions.assertThrows(IOException.class, () -> PDDestination.create(base))
        COSArray base = new COSArray();
        Assertions.assertThrows(IOException.class, () -> PDDestination.create(base));
    }
}