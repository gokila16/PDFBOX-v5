package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDNamedDestination_setNamedDestination_Test {

    @Test
    public void testSetNamedDestination_WithValidDestination_ShouldSetNamedDestination() throws IOException {
        // Arrange
        PDNamedDestination namedDestination = new PDNamedDestination();
        String validDestination = "MyDestination";

        // Act
        namedDestination.setNamedDestination(validDestination);

        // Assert
        assertEquals(new COSString(validDestination), namedDestination.getNamedDestination());
    }

    @Test
    public void testSetNamedDestination_WithNullDestination_ShouldClearNamedDestination() throws IOException {
        // Arrange
        PDNamedDestination namedDestination = new PDNamedDestination();

        // Act
        namedDestination.setNamedDestination(null);

        // Assert
        assertEquals(null, namedDestination.getNamedDestination());
    }

    @Test
    public void testSetNamedDestination_WithEmptyString_ShouldSetNamedDestinationToEmpty() throws IOException {
        // Arrange
        PDNamedDestination namedDestination = new PDNamedDestination();
        String emptyDestination = "";

        // Act
        namedDestination.setNamedDestination(emptyDestination);

        // Assert
        assertEquals(new COSString(emptyDestination), namedDestination.getNamedDestination());
    }

    @Test
    public void testSetNamedDestination_WhenIOExceptionOccurs_ShouldThrowIOException() {
        // Arrange
        PDNamedDestination namedDestination = new PDNamedDestination() {
            @Override
            public void setNamedDestination(String dest) throws IOException {
                throw new IOException("Simulated IOException");
            }
        };

        // Act & Assert
        assertThrows(IOException.class, () -> namedDestination.setNamedDestination("SomeDestination"));
    }
}