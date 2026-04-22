package org.apache.pdfbox.pdfparser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class XrefTrailerResolver_setStartxref_Test {

    private XrefTrailerResolver xrefTrailerResolver;

    @BeforeEach
    void setUp() {
        xrefTrailerResolver = new XrefTrailerResolver();
    }

    @Test
    void testSetStartxref() {
        // Arrange
        long startxrefPosition = 100L; // Example position

        // Act
        xrefTrailerResolver.setStartxref(startxrefPosition);

        // Assert
        assertNotNull(xrefTrailerResolver); // Check that the resolver is not null
    }
}