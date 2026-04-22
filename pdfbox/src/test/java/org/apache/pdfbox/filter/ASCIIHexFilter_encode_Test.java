package org.apache.pdfbox.filter;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.filter.ASCIIHexFilter;
import org.apache.pdfbox.util.Hex;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ASCIIHexFilter_encode_Test
{
    @Test
    public void encode_nonEmptyInput_writesHexAndFlushes() throws IOException
    {
        // Setup:
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream input = new ByteArrayInputStream(new byte[] { (byte)0x01, (byte)0xAB, (byte)0xFF, (byte)0x00 });
        ByteArrayOutputStream encoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();

        // Method calls:
        instance.encode(input, encoded, parameters);

        // Assertions:
        Assertions.assertEquals("01ABFF00", encoded.toString());
    }

    @Test
    public void encode_emptyInput_flushesOutput() throws IOException
    {
        // Setup:
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream input = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream encoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();

        // Method calls:
        instance.encode(input, encoded, parameters);

        // Assertions:
        Assertions.assertEquals("", encoded.toString());
    }

    @Test
    public void encode_inputReadThrowsIOException_rethrows()
    {
        // Setup:
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream input = new InputStream()
        {
            @Override
            public int read() throws IOException
            {
                throw new IOException("Simulated IOException from input.read()");
            }
        };
        ByteArrayOutputStream encoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.encode(input, encoded, parameters));
    }

    @Test
    public void encode_outputWriteThrowsIOException_rethrows()
    {
        // Setup:
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream input = new ByteArrayInputStream(new byte[] { (byte)0x01 });
        OutputStream encoded = new OutputStream()
        {
            @Override
            public void write(int b) throws IOException
            {
                throw new IOException("Simulated IOException from output.write()");
            }
        };
        COSDictionary parameters = new COSDictionary();

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.encode(input, encoded, parameters));
    }

    @Test
    public void encode_outputFlushThrowsIOException_rethrows()
    {
        // Setup:
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream input = new ByteArrayInputStream(new byte[] { (byte)0x01 });
        OutputStream encoded = new OutputStream()
        {
            @Override
            public void write(int b) throws IOException
            {
                // Do nothing, just allow the write to pass so flush is called
            }

            @Override
            public void flush() throws IOException
            {
                throw new IOException("Simulated IOException from output.flush()");
            }
        };
        COSDictionary parameters = new COSDictionary();

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.encode(input, encoded, parameters));
    }
}