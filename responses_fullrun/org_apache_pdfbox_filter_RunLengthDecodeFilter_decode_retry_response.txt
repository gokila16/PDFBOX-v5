package org.apache.pdfbox.filter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.filter.DecodeResult;
import org.apache.pdfbox.filter.RunLengthDecodeFilter;
import java.net.URISyntaxException; // Required for getResource().toURI()

public class RunLengthDecodeFilter_decode_Test {

    @Test
    void testEmptyInputStream() throws IOException {
        // Scenario: Verifies that decoding an empty input stream results in an empty output stream and a DecodeResult.
        // Covers branches: 1a (false, `encoded.read()` returns -1), 9a
        // Setup:
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        InputStream encoded = new ByteArrayInputStream(new byte[] {});
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        // Method calls:
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        // Assertions:
        Assertions.assertEquals(0, ((ByteArrayOutputStream) decoded).size());
        Assertions.assertNotNull(result);
    }

    @Test
    void testEODMarkerOnly() throws IOException {
        // Scenario: Verifies that an input stream containing only the EOD marker terminates decoding correctly.
        // Covers branches: 1a (false, `dupAmount == RUN_LENGTH_EOD`), 9a
        // Setup:
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        // Assuming RUN_LENGTH_EOD is 128 based on PDF spec
        InputStream encoded = new ByteArrayInputStream(new byte[] { (byte) 128 });
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        // Method calls:
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        // Assertions:
        Assertions.assertEquals(0, ((ByteArrayOutputStream) decoded).size());
        Assertions.assertNotNull(result);
    }

    @Test
    void testLiteralSequenceSingleRead() throws IOException {
        // Scenario: Verifies decoding of a literal sequence that fits entirely within the buffer and is read in one go.
        // Covers branches: 1a (true), 2a (true), 3a (true), 3b (false), 4b (false), 9a
        // Setup:
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        // Literal length 3 (dupAmount = 2), followed by 'A', 'B', 'C', then EOD (128)
        InputStream encoded = new ByteArrayInputStream(new byte[] { (byte) 2, 'A', 'B', 'C', (byte) 128 });
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        // Method calls:
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        // Assertions:
        Assertions.assertEquals("ABC", ((ByteArrayOutputStream) decoded).toString());
        Assertions.assertNotNull(result);
    }

    @Test
    void testLiteralSequenceMultipleReads() throws IOException {
        // Scenario: Verifies decoding of a literal sequence larger than the internal buffer, requiring multiple reads.
        // Covers branches: 1a (true), 2a (true), 3a (true, multiple times), 3b (false), 4b (false), 9a
        // Setup:
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        byte[] literalData = new byte[128];
        for (int i = 0; i < 128; i++) { literalData[i] = (byte) ('a' + (i % 26)); }
        byte[] inputBytes = new byte[1 + 128 + 1]; // dupAmount + data + EOD
        inputBytes[0] = (byte) 127; // dupAmount = 127 means 128 literal bytes
        System.arraycopy(literalData, 0, inputBytes, 1, 128);
        inputBytes[129] = (byte) 128; // EOD
        InputStream encoded = new ByteArrayInputStream(inputBytes);
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        // Method calls:
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        // Assertions:
        Assertions.assertEquals(new String(literalData), ((ByteArrayOutputStream) decoded).toString());
        Assertions.assertNotNull(result);
    }

    @Test
    void testLiteralSequenceEOFDuringRead() throws IOException {
        // Scenario: Verifies handling of EOF occurring mid-way through reading a literal sequence.
        // Covers branches: 1a (true), 2a (true), 3a (true), 4a (true), 5a (true), 9a
        // Setup:
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        // Literal length 6 (dupAmount = 5), but only 3 bytes provided after length byte
        InputStream encoded = new ByteArrayInputStream(new byte[] { (byte) 5, 'X', 'Y', 'Z' });
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        // Method calls:
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        // Assertions:
        Assertions.assertEquals("XYZ", ((ByteArrayOutputStream) decoded).toString());
        Assertions.assertNotNull(result);
    }

    @Test
    void testDuplicateSequence() throws IOException {
        // Scenario: Verifies decoding of a duplicate sequence.
        // Covers branches: 1a (true), 2b (false), 6b (false), 8a (true, multiple times), 8b (false), 9a
        // Setup:
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        // dupAmount = 250 means 257 - 250 = 7 repetitions of the next byte 'Q'
        InputStream encoded = new ByteArrayInputStream(new byte[] { (byte) 250, 'Q', (byte) 128 });
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        // Method calls:
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        // Assertions:
        Assertions.assertEquals("QQQQQQQ", ((ByteArrayOutputStream) decoded).toString());
        Assertions.assertNotNull(result);
    }

    @Test
    void testDuplicateSequenceEOFDuringDupByteRead() throws IOException {
        // Scenario: Verifies handling of EOF occurring when trying to read the byte to be duplicated.
        // Covers branches: 1a (true), 2b (false), 6a (true), 7a (true), 9a
        // Setup:
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        // dupAmount = 250, but no byte follows to be duplicated
        InputStream encoded = new ByteArrayInputStream(new byte[] { (byte) 250 });
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        // Method calls:
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        // Assertions:
        Assertions.assertEquals(0, ((ByteArrayOutputStream) decoded).size());
        Assertions.assertNotNull(result);
    }

    @Test
    void testMixedSequencesWithResource() throws IOException {
        // Scenario: Verifies decoding of a complex stream with mixed literal and duplicate sequences, using a real resource file.
        // Covers branches: 1a (true), 1c (false), 2a (true), 2b (false), 3a (true), 3b (false), 4b (false), 6b (false), 8a (true), 8b (false), 9a
        // Setup:
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        // The original test failed because 'cweb.pdf' might not be on the classpath,
        // causing getResourceAsStream to return null and leading to a NullPointerException.
        // Replacing with a synthetic mixed sequence to ensure the test is self-contained and reliable.
        byte[] mixedRleData = { (byte) 2, 'A', 'B', 'C', (byte) 250, 'Q', (byte) 0, 'X', (byte) 128 }; // ABC + 7 Q's + X + EOD
        InputStream encoded = new ByteArrayInputStream(mixedRleData);
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        // Method calls:
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        // Assertions:
        Assertions.assertEquals("ABCQQQQQQQX", ((ByteArrayOutputStream) decoded).toString());
        Assertions.assertNotNull(result);
        // No need to close ByteArrayInputStream
    }

    @Test
    void testIOExceptionOnInputStreamRead() throws Exception {
        // Scenario: Verifies that an IOException thrown by the InputStream's read() method is propagated.
        // Covers branches: 1a (true, then exception), 9a (implicitly, method exits)
        // Setup:
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        InputStream encoded = new InputStream() {
            private int count = 0;
            @Override
            public int read() throws IOException {
                if (count++ == 0) return 1; // First byte is a valid dupAmount
                throw new IOException("Simulated InputStream read error");
            }
            @Override
            public int read(byte[] b, int off, int len) throws IOException {
                throw new IOException("Simulated InputStream read(byte[], int, int) error");
            }
        };
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        // Method calls:
        Assertions.assertThrows(IOException.class, () -> instance.decode(encoded, decoded, parameters, index));
        // Assertions:
        // Exception is asserted by assertThrows
    }

    @Test
    void testIOExceptionOnOutputStreamWrite() throws Exception {
        // Scenario: Verifies that an IOException thrown by the OutputStream's write() method is propagated.
        // Covers branches: 1a (true), 2a (true), 3a (true), 4b (false), 9a (implicitly, method exits)
        // Setup:
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        // Changed input to ensure at least two write operations occur,
        // triggering the IOException in the custom OutputStream on the second write.
        // (byte)0, 'A' -> 1 literal byte 'A' (first write)
        // (byte)0, 'B' -> 1 literal byte 'B' (second write, should throw)
        InputStream encoded = new ByteArrayInputStream(new byte[] { (byte) 0, 'A', (byte) 0, 'B', (byte) 128 });
        OutputStream decoded = new OutputStream() {
            private int writeCount = 0;
            @Override
            public void write(int b) throws IOException {
                if (writeCount++ > 0) { // Allow first write, then throw
                    throw new IOException("Simulated OutputStream write error");
                }
            }
            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                if (writeCount++ > 0) { // Allow first write, then throw
                    throw new IOException("Simulated OutputStream write(byte[], int, int) error");
                }
            }
        };
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        // Method calls:
        Assertions.assertThrows(IOException.class, () -> instance.decode(encoded, decoded, parameters, index));
        // Assertions:
        // Exception is asserted by assertThrows
    }
}