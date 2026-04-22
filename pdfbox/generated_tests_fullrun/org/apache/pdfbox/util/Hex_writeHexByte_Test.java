package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.function.Executable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.NullPointerException;

public class Hex_writeHexByte_Test
{
    // Assuming the Hex class exists and has the writeHexByte method
    // and any necessary internal constants/methods like HEX_BYTES, getHighNibble, getLowNibble.
    // For the purpose of this test class, we only need to call Hex.writeHexByte.

    @Test
    void writeHexByte_positiveByte_writesCorrectHex() throws IOException
    {
        // Setup:
        byte b = (byte) 0x0A; // Represents 10, should be "0A"
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        // Method calls:
        Hex.writeHexByte(b, output);
        // Assertions:
        assertEquals("0A", output.toString());
    }

    @Test
    void writeHexByte_zeroByte_writesCorrectHex() throws IOException
    {
        // Setup:
        byte b = (byte) 0x00; // Should be "00"
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        // Method calls:
        Hex.writeHexByte(b, output);
        // Assertions:
        assertEquals("00", output.toString());
    }

    @Test
    void writeHexByte_negativeByte_writesCorrectHex() throws IOException
    {
        // Setup:
        byte b = (byte) 0xFF; // Represents -1, should be "FF"
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        // Method calls:
        Hex.writeHexByte(b, output);
        // Assertions:
        assertEquals("FF", output.toString());
    }

    @Test
    void writeHexByte_maxPositiveByte_writesCorrectHex() throws IOException
    {
        // Setup:
        byte b = (byte) 0x7F; // Represents 127, should be "7F"
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        // Method calls:
        Hex.writeHexByte(b, output);
        // Assertions:
        assertEquals("7F", output.toString());
    }

    @Test
    void writeHexByte_minNegativeByte_writesCorrectHex() throws IOException
    {
        // Setup:
        byte b = (byte) 0x80; // Represents -128, should be "80"
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        // Method calls:
        Hex.writeHexByte(b, output);
        // Assertions:
        assertEquals("80", output.toString());
    }

    @Test
    void writeHexByte_ioExceptionOnFirstWrite_throwsIOException()
    {
        // Setup:
        byte b = (byte) 0x12;
        OutputStream output = new OutputStream() {
            private int callCount = 0;
            @Override
            public void write(int b) throws IOException {
                callCount++;
                if (callCount == 1) {
                    throw new IOException("Simulated IOException on first write");
                }
                // For the purpose of this test, we don't care about subsequent writes
                // if the first one fails. If it reaches here, it means the first write
                // didn't throw, which is not the scenario we're testing.
            }
        };
        // Method calls:
        Executable executable = () -> Hex.writeHexByte(b, output);
        // Assertions:
        assertThrows(IOException.class, executable);
    }

    @Test
    void writeHexByte_ioExceptionOnSecondWrite_throwsIOException()
    {
        // Setup:
        byte b = (byte) 0x12;
        OutputStream output = new OutputStream() {
            private int callCount = 0;
            @Override
            public void write(int b) throws IOException {
                callCount++;
                if (callCount == 2) {
                    throw new IOException("Simulated IOException on second write");
                }
                // Simulate successful first write
            }
        };
        // Method calls:
        Executable executable = () -> Hex.writeHexByte(b, output);
        // Assertions:
        assertThrows(IOException.class, executable);
    }

    @Test
    void writeHexByte_nullOutputStream_throwsNullPointerException()
    {
        // Setup:
        byte b = (byte) 0x12;
        OutputStream output = (OutputStream) null;
        // Method calls:
        Executable executable = () -> Hex.writeHexByte(b, output);
        // Assertions:
        assertThrows(NullPointerException.class, executable);
    }
}