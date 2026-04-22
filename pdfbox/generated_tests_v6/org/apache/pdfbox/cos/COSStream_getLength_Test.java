package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.pdfbox.io.RandomAccessOutputStream;
import org.apache.pdfbox.io.RandomAccessRead;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSStream_getLength_Test {

    @Test
    public void happyPathGetLength() throws IOException {
        RandomAccessOutputStream randomAccessOutputStream = new RandomAccessOutputStream(new RandomAccessRead() {
            @Override
            public void close() throws IOException {
            }
        });
        COSStream cosStream = new COSStream(randomAccessOutputStream);
        long length = cosStream.getLength();
        long expectedLength = 0; // Assuming the expected length is 0 for a new COSStream
        Assertions.assertEquals(expectedLength, length);
    }

    @Test
    public void illegalStateExceptionWhenWriting() throws IOException {
        RandomAccessOutputStream randomAccessOutputStream = new RandomAccessOutputStream(new RandomAccessRead() {
            @Override
            public void close() throws IOException {
            }
        });
        COSStream cosStream = new COSStream(randomAccessOutputStream);
        // Set the isWriting flag to true
        cosStream.setWriting(true); // Assuming there is a method to set this flag
        Assertions.assertThrows(IllegalStateException.class, () -> cosStream.getLength());
    }

    @Test
    public void edgeCaseGetLength() throws IOException {
        COSStream cosStream = new COSStream(new RandomAccessOutputStream(new RandomAccessRead() {
            @Override
            public void close() throws IOException {
            }
        })); // Assuming a constructor that initializes a COSStream
        long length = cosStream.getLength();
        Assertions.assertEquals(0, length);
    }
}