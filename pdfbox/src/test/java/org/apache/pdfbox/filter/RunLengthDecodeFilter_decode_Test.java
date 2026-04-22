package org.apache.pdfbox.filter;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

public class RunLengthDecodeFilter_decode_Test {

    @Test
    void decodeEmptyStream() throws IOException {
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        byte[] inputBytes = {};
        InputStream encoded = new ByteArrayInputStream(inputBytes);
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        // Method calls as per plan
        instance.decode(encoded, decoded, parameters, index);

        // Assertions as per plan
        assertEquals(0, ((ByteArrayOutputStream) decoded).toByteArray().length);
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        assertNotNull(result);
        assertSame(parameters, result.getParameters());
    }

    @Test
    void decodeStreamWithOnlyEOD() throws IOException {
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        // Assuming RUN_LENGTH_EOD is 128
        byte[] inputBytes = {128};
        InputStream encoded = new ByteArrayInputStream(inputBytes);
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        // Method calls as per plan
        instance.decode(encoded, decoded, parameters, index);

        // Assertions as per plan
        assertArrayEquals(new byte[]{}, ((ByteArrayOutputStream) decoded).toByteArray());
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        assertNotNull(result);
        assertSame(parameters, result.getParameters());
    }

    @Test
    void decodeLiteralSequence() throws IOException {
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        // Literal sequence: 2 bytes (0-indexed length) + 1 = 3 bytes. Followed by EOD.
        // Assuming RUN_LENGTH_EOD is 128
        byte[] inputBytes = {2, 'A', 'B', 'C', 128};
        InputStream encoded = new ByteArrayInputStream(inputBytes);
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        // Method calls as per plan
        instance.decode(encoded, decoded, parameters, index);

        // Assertions as per plan
        assertArrayEquals(new byte[]{'A', 'B', 'C'}, ((ByteArrayOutputStream) decoded).toByteArray());
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        assertNotNull(result);
        assertSame(parameters, result.getParameters());
    }

    @Test
    void decodeLiteralSequenceMultipleReads() throws IOException {
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        // Literal sequence: 127 bytes (0-indexed length) + 1 = 128 bytes. Followed by EOD.
        // This will fill the 128-byte buffer exactly once.
        // Assuming RUN_LENGTH_EOD is 128
        byte[] literalData = new byte[128];
        Arrays.fill(literalData, (byte) 'X');
        byte[] inputBytes = new byte[1 + literalData.length + 1];
        inputBytes[0] = 127; // dupAmount = 127, so 128 bytes to copy
        System.arraycopy(literalData, 0, inputBytes, 1, literalData.length);
        inputBytes[inputBytes.length - 1] = 128; // EOD
        InputStream encoded = new ByteArrayInputStream(inputBytes);
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        // Method calls as per plan
        instance.decode(encoded, decoded, parameters, index);

        // Assertions as per plan
        assertArrayEquals(literalData, ((ByteArrayOutputStream) decoded).toByteArray());
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        assertNotNull(result);
        assertSame(parameters, result.getParameters());
    }

    @Test
    void decodeRepeatSequence() throws IOException {
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        // Repeat sequence: dupAmount = 252 means 257 - 252 = 5 repeats of the next byte.
        // Assuming RUN_LENGTH_EOD is 128
        byte[] inputBytes = {(byte) 252, 'Y', 128};
        InputStream encoded = new ByteArrayInputStream(inputBytes);
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        // Method calls as per plan
        instance.decode(encoded, decoded, parameters, index);

        // Assertions as per plan
        assertArrayEquals(new byte[]{'Y', 'Y', 'Y', 'Y', 'Y'}, ((ByteArrayOutputStream) decoded).toByteArray());
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        assertNotNull(result);
        assertSame(parameters, result.getParameters());
    }

    @Test
    void decodeMixedSequences() throws IOException {
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        // Sequence: Literal (2 bytes: 'A','B','C'), Repeat (5 'Y's), Literal (1 byte: 'D'), EOD
        // Assuming RUN_LENGTH_EOD is 128
        byte[] inputBytes = {2, 'A', 'B', 'C', (byte) 252, 'Y', 0, 'D', 128};
        InputStream encoded = new ByteArrayInputStream(inputBytes);
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        // Method calls as per plan
        instance.decode(encoded, decoded, parameters, index);

        // Assertions as per plan
        assertArrayEquals(new byte[]{'A', 'B', 'C', 'Y', 'Y', 'Y', 'Y', 'Y', 'D'}, ((ByteArrayOutputStream) decoded).toByteArray());
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        assertNotNull(result);
        assertSame(parameters, result.getParameters());
    }

    @Test
    void decodeLiteralSequenceWithEOF() throws IOException {
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        // Literal sequence: 2 bytes (0-indexed length) + 1 = 3 bytes. Only 2 bytes provided, then EOF.
        byte[] inputBytes = {2, 'A', 'B'};
        InputStream encoded = new ByteArrayInputStream(inputBytes);
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        // Method calls as per plan
        instance.decode(encoded, decoded, parameters, index);

        // Assertions as per plan
        assertArrayEquals(new byte[]{'A', 'B'}, ((ByteArrayOutputStream) decoded).toByteArray());
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        assertNotNull(result);
        assertSame(parameters, result.getParameters());
    }

    @Test
    void decodeRepeatSequenceWithEOF() throws IOException {
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        // Repeat sequence: dupAmount = 252 (5 repeats). No byte to repeat, then EOF.
        byte[] inputBytes = {(byte) 252};
        InputStream encoded = new ByteArrayInputStream(inputBytes);
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        // Method calls as per plan
        instance.decode(encoded, decoded, parameters, index);

        // Assertions as per plan
        assertArrayEquals(new byte[]{}, ((ByteArrayOutputStream) decoded).toByteArray());
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        assertNotNull(result);
        assertSame(parameters, result.getParameters());
    }
}