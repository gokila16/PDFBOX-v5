package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.*;
import java.io.IOException;
import org.apache.pdfbox.cos.COSString; // Required for assertions on internal state
// The class under test is in the same package, so no explicit import is strictly needed for PDNamedDestination itself,
// but it's good practice to include it if it were in a different package.
// For this specific case, PDNamedDestination is in the same package as the test class.

public class PDNamedDestination_setNamedDestination_Test {

    @Test
    void setNamedDestinationWithNull() throws IOException {
        // Setup: PDNamedDestination instance = new PDNamedDestination();
        PDNamedDestination instance = new PDNamedDestination();

        // Method calls: instance.setNamedDestination((String) null);
        instance.setNamedDestination((String) null);

        // Assertions: No exception is thrown.
        // And verify the internal state as per scenario: sets the internal named destination to null.
        Assertions.assertNull(instance.getNamedDestination(), "Named destination should be null after setting null.");
    }

    @Test
    void setNamedDestinationWithNonNullString() throws IOException {
        // Setup: PDNamedDestination instance = new PDNamedDestination();
        PDNamedDestination instance = new PDNamedDestination();

        // Method calls: String dest = "test"; instance.setNamedDestination(dest);
        String dest = "test";
        instance.setNamedDestination(dest);

        // Assertions: No exception is thrown.
        // And verify the internal state as per scenario: creates a COSString internally.
        COSString actualCosString = instance.getNamedDestination();
        Assertions.assertNotNull(actualCosString, "Named destination should not be null.");
        Assertions.assertEquals(dest, actualCosString.getString(), "Named destination COSString value should match the input string.");
    }
}