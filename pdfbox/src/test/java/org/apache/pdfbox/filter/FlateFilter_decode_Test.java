package org.apache.pdfbox.filter;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.io.IOUtils;
import org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class FlateFilterDecodeTest
{
    @Test
    void decodeSuccessfullyWithValidInputs() throws IOException
    {
        FlateFilter instance = new FlateFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        ByteArrayOutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        DecodeResult result = instance.decode(encoded, decoded, parameters, index);

        assertNotNull(result);
        assertTrue(decoded.size() > 0);
        
        // Close the input stream used for the test
        if (encoded != null)
        {
            encoded.close();
        }
    }

    @Test
    void decodeThrowsIOExceptionWhenFlateFilterDecoderStreamConstructorFails() throws Exception
    {
        FlateFilter instance = new FlateFilter();
        // Custom InputStream that throws IOException on its first read() call
        class ThrowingInputStream extends InputStream {
            private boolean firstRead = true;
            @Override public int read() throws IOException {
                if (firstRead) { firstRead = false; throw new IOException("Simulated constructor read error"); }
                return -1; // End of stream after error
            }
            @Override public int read(byte[] b, int off, int len) throws IOException {
                if (firstRead) { firstRead = false; throw new IOException("Simulated constructor read error"); }
                return -1; // End of stream after error
            }
        }
        InputStream encoded = new ThrowingInputStream();
        ByteArrayOutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        assertThrows(IOException.class, () -> instance.decode(encoded, decoded, parameters, index));
    }

    @Test
    void decodeThrowsIOExceptionWhenIOUtilsCopyFailsFromInputStream() throws Exception
    {
        FlateFilter instance = new FlateFilter();
        // Custom InputStream that throws IOException after a few reads
        class ThrowingAfterReadsInputStream extends InputStream {
            private final InputStream delegate = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
            private int readsCount = 0;
            private final int throwAfter = 10; // Throw after 10 reads
            
            @Override
            public int read() throws IOException {
                if (delegate == null) {
                    throw new IOException("Delegate InputStream is null, resource not found.");
                }
                if (readsCount >= throwAfter) { 
                    throw new IOException("Simulated read error during copy"); 
                }
                readsCount++;
                return delegate.read();
            }
            
            @Override
            public int read(byte[] b, int off, int len) throws IOException {
                if (delegate == null) {
                    throw new IOException("Delegate InputStream is null, resource not found.");
                }
                if (readsCount >= throwAfter) { 
                    throw new IOException("Simulated read error during copy"); 
                }
                readsCount++;
                return delegate.read(b, off, len);
            }
            
            @Override
            public void close() throws IOException { 
                if (delegate != null) {
                    delegate.close(); 
                }
            }
        }
        InputStream encoded = new ThrowingAfterReadsInputStream();
        ByteArrayOutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        assertThrows(IOException.class, () -> instance.decode(encoded, decoded, parameters, index));
    }

    @Test
    void decodeThrowsIOExceptionWhenIOUtilsCopyFailsFromOutputStream() throws IOException
    {
        FlateFilter instance = new FlateFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        // Custom OutputStream that throws IOException on its first write() call
        class ThrowingOnWriteOutputStream extends OutputStream {
            private boolean firstWrite = true;
            @Override public void write(int b) throws IOException {
                if (firstWrite) { firstWrite = false; throw new IOException("Simulated write error during copy"); }
            }
            @Override public void write(byte[] b, int off, int len) throws IOException {
                if (firstWrite) { firstWrite = false; throw new IOException("Simulated write error during copy"); }
            }
        }
        OutputStream decoded = new ThrowingOnWriteOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        assertThrows(IOException.class, () -> instance.decode(encoded, decoded, parameters, index));
        
        // Close the input stream used for the test
        if (encoded != null)
        {
            encoded.close();
        }
    }

    @Test
    void decodeThrowsIOExceptionWhenWrapPredictorFlushFails() throws IOException
    {
        FlateFilter instance = new FlateFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        // Custom OutputStream that throws IOException on flush()
        class ThrowingOnFlushOutputStream extends OutputStream {
            private final ByteArrayOutputStream delegate = new ByteArrayOutputStream();
            @Override public void write(int b) throws IOException { delegate.write(b); }
            @Override public void write(byte[] b, int off, int len) throws IOException { delegate.write(b, off, len); }
            @Override public void flush() throws IOException { throw new IOException("Simulated flush error"); }
        }
        OutputStream decoded = new ThrowingOnFlushOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        assertThrows(IOException.class, () -> instance.decode(encoded, decoded, parameters, index));
        
        // Close the input stream used for the test
        if (encoded != null)
        {
            encoded.close();
        }
    }
}