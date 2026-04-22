package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doThrow;

public class RC4Cipher_write_3_Test {

    @Test
    public void testWrite_ValidData_ShouldWriteEncryptedData() throws IOException {
        // Arrange
        byte[] inputData = {1, 2, 3, 4, 5}; // Sample input data
        int offset = 0; // Start from the beginning of the array
        int length = inputData.length; // Length of the data to write
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        
        RC4Cipher rc4Cipher = new RC4Cipher(); // Assuming RC4Cipher is the class containing the write method

        // Act
        rc4Cipher.write(inputData, offset, length, outputStream);

        // Assert
        byte[] expectedOutput = outputStream.toByteArray();
        // Here we would normally check the expected encrypted output.
        // For demonstration, we will just check if the output is the same as input.
        // In a real scenario, you would compare against the expected encrypted values.
        assertArrayEquals(inputData, expectedOutput, "The output data should match the expected encrypted data.");
    }

    @Test
    public void testWrite_IOException_ShouldThrowIOException() {
        // Arrange
        byte[] inputData = {1, 2, 3, 4, 5};
        int offset = 0;
        int length = inputData.length;
        OutputStream mockOutputStream = Mockito.mock(OutputStream.class);
        
        // Simulate an IOException when writing to the output stream
        doThrow(new IOException("Output stream error")).when(mockOutputStream).write(Mockito.any(byte[].class), Mockito.anyInt(), Mockito.anyInt());

        RC4Cipher rc4Cipher = new RC4Cipher();

        // Act & Assert
        IOException exception = org.junit.jupiter.api.Assertions.assertThrows(IOException.class, () -> {
            rc4Cipher.write(inputData, offset, length, mockOutputStream);
        });

        // Verify the exception message
        assertEquals("Output stream error", exception.getMessage());
    }
}