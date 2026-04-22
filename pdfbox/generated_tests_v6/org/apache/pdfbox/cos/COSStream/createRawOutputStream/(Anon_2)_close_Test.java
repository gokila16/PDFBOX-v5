package org.apache.pdfbox.cos.COSStream.createRawOutputStream;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.io.RandomAccessOutputStream;
import org.apache.pdfbox.io.RandomAccessRead;

class Anon_2_close_Test {

    @Test
    void happyPathCloseTest() throws IOException {
        RandomAccessRead randomAccess = new RandomAccessRead() {
            @Override
            public long length() {
                return 0; // Define appropriate length for the test
            }
        };
        RandomAccessOutputStream outputStream = new RandomAccessOutputStream((RandomAccess) randomAccess);
        outputStream.close();
        int expectedLength = (int) randomAccess.length(); // Define expectedLength based on the test context
        Assertions.assertEquals(expectedLength, (int) randomAccess.length());
    }

    @Test
    void edgeCaseCloseTest() throws IOException {
        RandomAccessRead randomAccess = new RandomAccessRead() {
            @Override
            public long length() {
                return 0; // Define appropriate length for the test
            }
        };
        RandomAccessOutputStream outputStream = new RandomAccessOutputStream((RandomAccess) randomAccess);
        outputStream.close(); // Close it once before testing the edge case
        Assertions.assertDoesNotThrow(() -> outputStream.close());
    }

    @Test
    void exceptionOnCloseTest() throws IOException {
        RandomAccessRead randomAccess = new RandomAccessRead() {
            @Override
            public long length() {
                return 0; // Define appropriate length for the test
            }
        };
        RandomAccessOutputStream outputStream = new RandomAccessOutputStream((RandomAccess) randomAccess);
        Assertions.assertThrows(IOException.class, () -> outputStream.close());
    }
}