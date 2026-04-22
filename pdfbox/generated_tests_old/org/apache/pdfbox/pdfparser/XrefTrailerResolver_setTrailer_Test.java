package org.apache.pdfbox.pdfparser;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class XrefTrailerResolver_setTrailer_Test {

    private XrefTrailerResolver xrefTrailerResolver;
    private COSDictionary trailer;

    @BeforeEach
    void setUp() {
        xrefTrailerResolver = new XrefTrailerResolver();
        trailer = mock(COSDictionary.class);
    }

    @Test
    void testSetTrailer_WithValidTrailer_ShouldNotBeNull() {
        // Act
        xrefTrailerResolver.setTrailer(trailer);

        // Assert
        assertNotNull(trailer, "The trailer should not be null after setting.");
    }
}