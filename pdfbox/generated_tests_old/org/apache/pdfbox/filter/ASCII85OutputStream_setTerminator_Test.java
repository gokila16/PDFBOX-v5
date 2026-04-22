package org.apache.pdfbox.filter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;

class ASCII85OutputStream_setTerminator_Test {

    @Test
    void testSetTerminator_ValidCharacter_SetsTerminator() {
        // Arrange
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ASCII85OutputStream outputStream = new ASCII85OutputStream(byteArrayOutputStream);
        char validTerminator = 'x'; // A valid character between 118 and 126

        // Act
        outputStream.setTerminator(validTerminator);

        // Assert
        assertEquals(validTerminator, outputStream.getTerminator(), "The terminator should be set to the valid character 'x'.");
    }

    @Test
    void testSetTerminator_CharacterBelowRange_ThrowsIllegalArgumentException() {
        // Arrange
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ASCII85OutputStream outputStream = new ASCII85OutputStream(byteArrayOutputStream);
        char invalidTerminator = 'a'; // A character below the valid range

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            outputStream.setTerminator(invalidTerminator);
        });
        assertEquals("Terminator must be 118-126 excluding z", exception.getMessage());
    }

    @Test
    void testSetTerminator_CharacterAboveRange_ThrowsIllegalArgumentException() {
        // Arrange
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ASCII85OutputStream outputStream = new ASCII85OutputStream(byteArrayOutputStream);
        char invalidTerminator = 127; // A character above the valid range

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            outputStream.setTerminator(invalidTerminator);
        });
        assertEquals("Terminator must be 118-126 excluding z", exception.getMessage());
    }

    @Test
    void testSetTerminator_CharacterZ_ThrowsIllegalArgumentException() {
        // Arrange
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ASCII85OutputStream outputStream = new ASCII85OutputStream(byteArrayOutputStream);
        char invalidTerminator = 'z'; // The character 'z' is not allowed

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            outputStream.setTerminator(invalidTerminator);
        });
        assertEquals("Terminator must be 118-126 excluding z", exception.getMessage());
    }
}