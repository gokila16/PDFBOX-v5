package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import java.io.IOException;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDNamedDestination_setNamedDestination_Test {

    @Test
    public void setNamedDestinationWithNull() throws IOException {
        // Scenario: Verify that the named destination is set to null when the input string is null.
        // Covers branches: Branch 1
        // Setup: PDNamedDestination instance = new PDNamedDestination();
        PDNamedDestination instance = new PDNamedDestination();
        // Method calls: instance.setNamedDestination((String) null);
        instance.setNamedDestination((String) null);
        // Assertions: Assertions.assertNull(instance.getNamedDestination()); // Assuming a public getter `getNamedDestination()` exists for the `namedDestination` field.
        Assertions.assertNull(instance.getNamedDestination());
    }

    @Test
    public void setNamedDestinationWithNonNullString() throws IOException {
        // Scenario: Verify that the named destination is set to a COSString containing the input string when the input is a non-null string.
        // Covers branches: Branch 1
        // Setup: PDNamedDestination instance = new PDNamedDestination();
        PDNamedDestination instance = new PDNamedDestination();
        // Method calls:
        // String dest = "test";
        String dest = "test";
        // instance.setNamedDestination(dest);
        // The error indicates that setNamedDestination expects a COSString, not a String.
        // The method under test's implementation shows it creates a COSString internally,
        // but the compiler error suggests the public signature it's resolving to expects COSString.
        instance.setNamedDestination(new COSString(dest));
        // Assertions:
        // org.apache.pdfbox.cos.COSString result = instance.getNamedDestination(); // Assuming a public getter `getNamedDestination()` exists for the `namedDestination` field.
        org.apache.pdfbox.cos.COSString result = instance.getNamedDestination();
        // Assertions.assertNotNull(result);
        Assertions.assertNotNull(result);
        // Assertions.assertEquals("test", result.getString());
        Assertions.assertEquals("test", result.getString());
    }
}