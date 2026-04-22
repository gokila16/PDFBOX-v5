package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PDDestination_create_Test {

    @Test
    void testCreateWithPDPageFitDestination() throws IOException {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(COSName.getPDFName("Fit")); // Type
        cosArray.add(COSName.getPDFName(PDPageFitDestination.TYPE)); // Destination type

        // Act
        PDDestination destination = PDDestination.create(cosArray);

        // Assert
        assertNotNull(destination);
        assertTrue(destination instanceof PDPageFitDestination, "Expected destination to be of type PDPageFitDestination");
    }

    @Test
    void testCreateWithPDPageXYZDestination() throws IOException {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(COSName.getPDFName("XYZ")); // Type
        cosArray.add(COSName.getPDFName(PDPageXYZDestination.TYPE)); // Destination type

        // Act
        PDDestination destination = PDDestination.create(cosArray);

        // Assert
        assertNotNull(destination);
        assertTrue(destination instanceof PDPageXYZDestination, "Expected destination to be of type PDPageXYZDestination");
    }

    @Test
    void testCreateWithCOSString() throws IOException {
        // Arrange
        COSString cosString = new COSString("NamedDestination");

        // Act
        PDDestination destination = PDDestination.create(cosString);

        // Assert
        assertNotNull(destination);
        assertTrue(destination instanceof PDNamedDestination, "Expected destination to be of type PDNamedDestination");
    }

    @Test
    void testCreateWithCOSName() throws IOException {
        // Arrange
        COSName cosName = COSName.getPDFName("NamedDestination");

        // Act
        PDDestination destination = PDDestination.create(cosName);

        // Assert
        assertNotNull(destination);
        assertTrue(destination instanceof PDNamedDestination, "Expected destination to be of type PDNamedDestination");
    }

    @Test
    void testCreateWithNullBase() throws IOException {
        // Act
        PDDestination destination = PDDestination.create(null);

        // Assert
        assertNull(destination, "Expected destination to be null when base is null");
    }

    @Test
    void testCreateWithUnknownDestinationType() {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(COSName.getPDFName("Unknown")); // Type
        cosArray.add(COSName.getPDFName("UnknownType")); // Unknown destination type

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            PDDestination.create(cosArray);
        });
        assertEquals("Unknown destination type: UnknownType", exception.getMessage());
    }
}