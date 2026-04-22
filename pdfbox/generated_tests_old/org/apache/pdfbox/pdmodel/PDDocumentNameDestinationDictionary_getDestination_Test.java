package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNull;

class PDDocumentNameDestinationDictionary_getDestination_Test {

    private PDDocumentNameDestinationDictionary nameDestinationDictionary;

    @BeforeEach
    void setUp() {
        // Initialize with an empty COSDictionary
        nameDestinationDictionary = new PDDocumentNameDestinationDictionary(new COSDictionary());
    }

    @Test
    void testGetDestinationWithNonExistentName() throws IOException {
        // Act
        Object result = nameDestinationDictionary.getDestination("NonExistentDestination");

        // Assert
        assertNull(result, "Expected a null destination for a non-existent name.");
    }
}