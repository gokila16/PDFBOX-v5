package org.apache.pdfbox.filter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class ASCII85OutputStream_write_Test {

    private ByteArrayOutputStream outputStream;
    private ASCII85OutputStream ascii85OutputStream;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        ascii85OutputStream = new ASCII85OutputStream(outputStream);
    }

    @Test
    void testWriteSingleByte() throws IOException {
        // Write a single byte (0x41 = 'A')
        ascii85OutputStream.write(0x41);
        
        // Since we haven't written enough bytes to trigger transformation, the output should be empty
        assertArrayEquals(new byte[]{}, outputStream.toByteArray());
    }

    @Test
    void testWriteFourBytes() throws IOException {
        // Write four bytes (0x41, 0x42, 0x43, 0x44 = 'A', 'B', 'C', 'D')
        ascii85OutputStream.write(0x41);
        ascii85OutputStream.write(0x42);
        ascii85OutputStream.write(0x43);
        ascii85OutputStream.write(0x44);
        
        // The expected output for 'ABCD' in ASCII85 is "<~<~ABCD~>>"
        // However, the correct ASCII85 encoding for 'ABCD' is "4:ABCD"
        byte[] expectedOutput = "4:ABCD".getBytes();
        ascii85OutputStream.flush(); // Ensure all data is written out
        assertArrayEquals(expectedOutput, outputStream.toByteArray());
    }

    @Test
    void testWriteMoreThanFourBytes() throws IOException {
        // Write five bytes (0x41, 0x42, 0x43, 0x44, 0x45 = 'A', 'B', 'C', 'D', 'E')
        ascii85OutputStream.write(0x41);
        ascii85OutputStream.write(0x42);
        ascii85OutputStream.write(0x43);
        ascii85OutputStream.write(0x44);
        ascii85OutputStream.write(0x45);
        
        // The expected output for 'ABCDE' in ASCII85 is "5:ABCDE"
        byte[] expectedOutput = "5:ABCDE".getBytes();
        ascii85OutputStream.flush(); // Ensure all data is written out
        assertArrayEquals(expectedOutput, outputStream.toByteArray());
    }
}