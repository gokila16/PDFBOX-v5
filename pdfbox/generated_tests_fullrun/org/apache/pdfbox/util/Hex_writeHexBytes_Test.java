package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class Hex_writeHexBytes_Test
{
    // Assuming Hex class exists with the static method:
    // public static void writeHexBytes(byte[] bytes, OutputStream output) throws IOException
    // And it internally calls writeHexByte(byte b, OutputStream output)

    @Test
    void shouldThrowNullPointerExceptionWhenBytesIsNull() throws Exception
    {
        byte[] bytes = null;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Assertions.assertThrows(NullPointerException.class, () -> Hex.writeHexBytes(bytes, output));
    }

    @Test
    void shouldWriteNothingWhenBytesIsEmpty() throws IOException
    {
        byte[] bytes = new byte[0];
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Hex.writeHexBytes(bytes, output);
        Assertions.assertEquals("", output.toString());
    }

    @Test
    void shouldWriteCorrectHexForSingleZeroByte() throws IOException
    {
        byte[] bytes = new byte[] { 0x00 };
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Hex.writeHexBytes(bytes, output);
        Assertions.assertEquals("00", output.toString());
    }

    @Test
    void shouldWriteCorrectHexForSingleMaxByte() throws IOException
    {
        byte[] bytes = new byte[] { (byte)0xFF };
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Hex.writeHexBytes(bytes, output);
        Assertions.assertEquals("FF", output.toString());
    }

    @Test
    void shouldWriteCorrectHexForMultipleBytes() throws IOException
    {
        byte[] bytes = new byte[] { 0x0A, 0x1B, (byte)0xCD, (byte)0xEF };
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Hex.writeHexBytes(bytes, output);
        Assertions.assertEquals("0A1BCDEF", output.toString());
    }

    @Test
    void shouldThrowNullPointerExceptionWhenOutputStreamIsNull() throws Exception
    {
        byte[] bytes = new byte[] { 0x01 };
        OutputStream output = (OutputStream) null;
        Assertions.assertThrows(NullPointerException.class, () -> Hex.writeHexBytes(bytes, output));
    }

    @Test
    void shouldPropagateIOExceptionFromOutputStream() throws Exception
    {
        byte[] bytes = new byte[] { 0x01, 0x02 };
        // Custom OutputStream that throws IOException on its second write call
        OutputStream output = new OutputStream() {
            private int writeCount = 0;
            @Override
            public void write(int b) throws IOException {
                writeCount++;
                // The writeHexByte method writes two characters (two calls to output.write(int b)) per byte.
                // So, for the second byte (0x02), the first write call for '0' will be writeCount=3,
                // and the second write call for '2' will be writeCount=4.
                // We want to throw when processing the *second* byte, which means after the first byte (0x01)
                // has been fully written (2 calls), and then during the processing of the second byte.
                // Let's make it throw on the 3rd write call, which corresponds to the first character of the second byte.
                if (writeCount > 2) { 
                    throw new IOException("Simulated IOException");
                }
            }
        };
        Assertions.assertThrows(IOException.class, () -> Hex.writeHexBytes(bytes, output));
    }
}