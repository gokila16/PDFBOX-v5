package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.OutputStream;
import java.io.IOException;

public class COSStream_getLength_Test {

    @Test
    public void getLengthThrowsIllegalStateExceptionWhenWriting() throws IOException {
        // Setup:
        COSStream stream = new COSStream(); // Assumes a public no-argument constructor for COSStream.
        OutputStream os = stream.createOutputStream(); // Assumes createOutputStream() sets isWriting to true.

        // Method calls:
        // stream.getLength()
        
        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> stream.getLength());
        // It is good practice to close the stream, even if an exception is thrown.
        os.close(); // Assumes OutputStream.close() is available and resets isWriting.
    }

    @Test
    public void getLengthReturnsCorrectValueWhenLengthIsSet() throws Exception {
        // Setup:
        COSStream stream = new COSStream(); // Assumes a public no-argument constructor for COSStream.
        int expectedLength = 12345;
        stream.setInt(COSName.LENGTH, expectedLength); // Assumes setInt(COSName, int) is available on COSStream (e.g., inherited from COSDictionary).

        // Method calls:
        long actualLength = stream.getLength();

        // Assertions:
        Assertions.assertEquals(expectedLength, actualLength);
    }

    @Test
    public void getLengthReturnsZeroWhenLengthIsNotSet() throws Exception {
        // Setup:
        COSStream stream = new COSStream(); // Assumes a public no-argument constructor for COSStream.
        // No length is set, so getInt(COSName.LENGTH, 0) should return the default value 0.

        // Method calls:
        long actualLength = stream.getLength();

        // Assertions:
        Assertions.assertEquals(0L, actualLength);
    }

    @Test
    public void getLengthReturnsCorrectValueAfterOutputStreamIsClosed() throws IOException {
        // Setup:
        COSStream stream = new COSStream(); // Assumes a public no-argument constructor for COSStream.
        OutputStream os = stream.createOutputStream(); // Sets isWriting to true.
        os.close(); // Assumes OutputStream.close() is available and resets isWriting to false.
        int expectedLength = 67890;
        stream.setInt(COSName.LENGTH, expectedLength); // Assumes setInt(COSName, int) is available.

        // Method calls:
        long actualLength = stream.getLength();

        // Assertions:
        Assertions.assertEquals(expectedLength, actualLength);
    }
}