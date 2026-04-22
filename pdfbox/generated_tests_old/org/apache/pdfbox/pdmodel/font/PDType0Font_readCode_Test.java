package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PDType0Font_readCode_Test {

    private PDType0Font pdType0Font;

    @BeforeEach
    void setUp() {
        // Create a new PDType0Font instance with a new COSDictionary
        pdType0Font = new PDType0Font(new COSDictionary());
    }

    @Test
    void testReadCodeThrowsIOExceptionWhenCMapIsNull() {
        // Arrange
        InputStream inputStream = new ByteArrayInputStream(new byte[]{});

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            pdType0Font.readCode(inputStream);
        });

        // Verify
        assertEquals("required cmap is null", exception.getMessage());
    }

    @Test
    void testReadCodeReturnsDefaultValueWhenCMapIsNotSet() throws IOException {
        // Arrange
        InputStream inputStream = new ByteArrayInputStream(new byte[]{});

        // Act
        int result = pdType0Font.readCode(inputStream);

        // Assert
        assertEquals(0, result, "The readCode method should return the default value when CMap is not set.");
    }
}