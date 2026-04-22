package org.apache.pdfbox.filter;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// The ASCIIHexFilter class and its dependencies (DecodeResult, COSDictionary, Log)
// are assumed to be available in the project's classpath.
// The implementation of ASCIIHexFilter.decode is provided in the problem description
// and is used as the method under test.

public class ASCIIHexFilter_decode_Test {

    @Test
    void testDecodeValidHexString() throws IOException {
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream encoded = new ByteArrayInputStream("414243".getBytes(StandardCharsets.US_ASCII));
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        DecodeResult result = instance.decode(encoded, decoded, parameters, index);

        Assertions.assertArrayEquals(new byte[]{0x41, 0x42, 0x43}, ((ByteArrayOutputStream) decoded).toByteArray());
        Assertions.assertNotNull(result);
        Assertions.assertSame(parameters, result.getParameters());
    }

    @Test
    void testDecodeEmptyInputStream() throws IOException {
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream encoded = new ByteArrayInputStream("".getBytes(StandardCharsets.US_ASCII));
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        DecodeResult result = instance.decode(encoded, decoded, parameters, index);

        Assertions.assertArrayEquals(new byte[]{}, ((ByteArrayOutputStream) decoded).toByteArray());
        Assertions.assertNotNull(result);
        Assertions.assertSame(parameters, result.getParameters());
    }

    @Test
    void testDecodeHexStringWithLeadingWhitespace() throws IOException {
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream encoded = new ByteArrayInputStream("  4142".getBytes(StandardCharsets.US_ASCII));
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        DecodeResult result = instance.decode(encoded, decoded, parameters, index);

        Assertions.assertArrayEquals(new byte[]{0x41, 0x42}, ((ByteArrayOutputStream) decoded).toByteArray());
        Assertions.assertNotNull(result);
        Assertions.assertSame(parameters, result.getParameters());
    }

    @Test
    void testDecodeHexStringWithInterspersedWhitespace() throws IOException {
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream encoded = new ByteArrayInputStream("41 42".getBytes(StandardCharsets.US_ASCII));
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        DecodeResult result = instance.decode(encoded, decoded, parameters, index);

        Assertions.assertArrayEquals(new byte[]{0x41, 0x42}, ((ByteArrayOutputStream) decoded).toByteArray());
        Assertions.assertNotNull(result);
        Assertions.assertSame(parameters, result.getParameters());
    }

    @Test
    void testDecodeHexStringWithEODMarker() throws IOException {
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream encoded = new ByteArrayInputStream("4142>".getBytes(StandardCharsets.US_ASCII));
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        DecodeResult result = instance.decode(encoded, decoded, parameters, index);

        Assertions.assertArrayEquals(new byte[]{0x41, 0x42}, ((ByteArrayOutputStream) decoded).toByteArray());
        Assertions.assertNotNull(result);
        Assertions.assertSame(parameters, result.getParameters());
    }

    @Test
    void testDecodeHexStringWithWhitespaceBeforeEOD() throws IOException {
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream encoded = new ByteArrayInputStream("4142  >".getBytes(StandardCharsets.US_ASCII));
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        DecodeResult result = instance.decode(encoded, decoded, parameters, index);

        Assertions.assertArrayEquals(new byte[]{0x41, 0x42}, ((ByteArrayOutputStream) decoded).toByteArray());
        Assertions.assertNotNull(result);
        Assertions.assertSame(parameters, result.getParameters());
    }
}