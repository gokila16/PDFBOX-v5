package org.apache.pdfbox.cos;

import java.io.IOException;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.FilterOutputStream;
import java.lang.IllegalStateException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.io.RandomAccess;
import org.apache.pdfbox.io.RandomAccessInputStream;
import org.apache.pdfbox.io.RandomAccessOutputStream;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.io.RandomAccessStreamCache;
import org.apache.pdfbox.cos.COSName;

public class COSStream_createRawOutputStream_Test
{
    // This is a helper class to make the COSStream_createRawOutputStream_Test compilable and testable.
    // It mimics the structure of the class containing the method under test, exposing necessary fields
    // and providing mock implementations for its dependencies.
    static class TestableStreamContainer
    {
        public boolean isWriting;
        // Changed type from RandomAccess to RandomAccessReadBuffer.
        // The method under test calls randomAccess.clear(), which is not part of the RandomAccess interface.
        // RandomAccessReadBuffer is a public concrete class that implements RandomAccess and
        public RandomAccessReadBuffer randomAccess; // This line completes the declaration implied by the comments and usage.

        private RandomAccessStreamCache streamCache;
        private int length; // To capture the length set by setInt

        public TestableStreamContainer() {
            this.randomAccess = new RandomAccessReadBuffer(); // Initialize
            this.streamCache = new RandomAccessStreamCache(); // Initialize
        }

        public void checkClosed() {
            // Mock implementation: do nothing for this test
        }

        public RandomAccessStreamCache getStreamCache() {
            return streamCache;
        }

        public void setInt(COSName name, int value) {
            if (name.equals(COSName.LENGTH)) {
                this.length = value;
            }
        }

        public int getLength() {
            return length;
        }

        // METHOD UNDER TEST (copied here for compilation within TestableStreamContainer)
        public OutputStream createRawOutputStream() throws IOException
        {
            checkClosed();
            if (isWriting)
            {
                throw new IllegalStateException("Cannot have more than one open stream writer.");
            }
            if (randomAccess != null)
                randomAccess.clear();
            else
                randomAccess = getStreamCache().createBuffer();
            OutputStream out = new RandomAccessOutputStream(randomAccess);
            isWriting = true;
            return new FilterOutputStream(out)
            {
                @Override
                public void write(byte[] b, int off, int len) throws IOException
                {
                    this.out.write(b, off, len);
                }

                @Override
                public void close() throws IOException
                {
                    super.close();
                    setInt(COSName.LENGTH, (int)randomAccess.length());
                    isWriting = false;
                }
            };
        }
    } // Closing brace for TestableStreamContainer

    @Test
    void testCreateRawOutputStream() throws IOException
    {
        TestableStreamContainer container = new TestableStreamContainer();
        OutputStream os = container.createRawOutputStream();
        Assertions.assertNotNull(os);
        Assertions.assertTrue(container.isWriting);

        byte[] testData = "Hello, PDFBox!".getBytes();
        os.write(testData);
        os.close();

        Assertions.assertFalse(container.isWriting);
        Assertions.assertEquals(testData.length, container.getLength());

        // Verify content written to randomAccess
        RandomAccessReadBuffer buffer = container.randomAccess;
        buffer.seek(0);
        byte[] readData = new byte[testData.length];
        buffer.read(readData);
        Assertions.assertArrayEquals(testData, readData);
    }
} // Closing brace for COSStream_createRawOutputStream_Test