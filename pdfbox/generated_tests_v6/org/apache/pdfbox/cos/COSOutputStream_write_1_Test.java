package org.apache.pdfbox.cos;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import org.apache.pdfbox.filter.Filter;
import org.apache.pdfbox.io.RandomAccessOutputStream;
import org.apache.pdfbox.io.RandomAccessStreamCache;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSOutputStream_write_1_Test {

    private OutputStream buffer;
    private COSOutputStream receiver; // Assuming COSOutputStream is the class under test

    @Test
    public void writeToBuffer_happyPath() throws IOException {
        RandomAccessOutputStream randomAccessOutputStream = new RandomAccessOutputStream((RandomAccess) null); // Corrected constructor usage
        buffer = randomAccessOutputStream; // Assuming RandomAccessOutputStream is a valid buffer
        receiver = new COSOutputStream(List.of(), null, buffer, new RandomAccessStreamCache()); // Corrected constructor usage
        int b = 65; // Example byte to write
        String expectedOutput = "A"; // Assuming expectedOutput is defined based on the test context

        receiver.write(b);
        Assertions.assertEquals(expectedOutput, buffer.toString());
    }

    @Test
    public void writeToSuper_happyPath() throws IOException {
        buffer = (OutputStream) null;
        receiver = new COSOutputStream(List.of(), null, buffer, new RandomAccessStreamCache()); // Corrected constructor usage
        int b = 65; // Example byte to write
        String expectedOutput = "A"; // Assuming expectedOutput is defined based on the test context

        receiver.write(b);
        Assertions.assertEquals(expectedOutput, buffer.toString()); // Assuming superOutput is defined based on the test context
    }

    @Test
    public void write_nullBuffer_throwsIOException() {
        buffer = (OutputStream) null;
        receiver = new COSOutputStream(List.of(), null, buffer, new RandomAccessStreamCache()); // Corrected constructor usage
        int b = 65; // Example byte to write

        Assertions.assertThrows(IOException.class, () -> receiver.write(b));
    }
}