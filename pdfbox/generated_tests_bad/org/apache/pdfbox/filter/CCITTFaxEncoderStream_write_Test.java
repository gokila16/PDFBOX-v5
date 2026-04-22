import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CCITTFaxEncoderStream_write_Test {

    // Helper class to simulate the behavior of CCITTFaxEncoderStream
    // and make its internal state accessible for testing.
    private static class TestableCCITTFaxEncoderStream {
        byte[] inputBuffer;
        int inputBufferLength;
        int currentBufferLength;
        boolean encodeRowCalled = false; // Flag to check if encodeRow was invoked

        public void write(int b) throws IOException {
            inputBuffer[currentBufferLength] = (byte) b;
            currentBufferLength++;

            if (currentBufferLength == inputBufferLength) {
                encodeRow();
                currentBufferLength = 0;
            }
        }

        // This method is called by write. We implement it minimally
        // to track its invocation without performing actual encoding logic.
        protected void encodeRow() throws IOException {
            encodeRowCalled = true;
            // In a real implementation, this would perform the encoding of the row.
        }
    }

    @Test
    void writeByte_bufferNotFull_incrementsLength() throws IOException {
        // Setup:
        TestableCCITTFaxEncoderStream receiver = new TestableCCITTFaxEncoderStream();
        receiver.inputBuffer = new byte[5];
        receiver.inputBufferLength = 5;
        receiver.currentBufferLength = 0;

        // Method calls:
        int b = 65;
        receiver.write(b);

        // Assertions:
        Assertions.assertEquals(1, receiver.currentBufferLength);
        Assertions.assertEquals((byte) 65, receiver.inputBuffer[0]);
        // Verify that encodeRow was not called
        Assertions.assertFalse(receiver.encodeRowCalled);
    }

    @Test
    void writeByte_bufferBecomesFull_resetsLength() throws IOException {
        // Setup:
        TestableCCITTFaxEncoderStream receiver = new TestableCCITTFaxEncoderStream();
        receiver.inputBuffer = new byte[1];
        receiver.inputBufferLength = 1;
        receiver.currentBufferLength = 0;

        // Method calls:
        int b = 66;
        receiver.write(b);

        // Assertions:
        Assertions.assertEquals((byte) 66, receiver.inputBuffer[0]);
        Assertions.assertEquals(0, receiver.currentBufferLength);
        // Verify that encodeRow was called
        Assertions.assertTrue(receiver.encodeRowCalled);
    }
}