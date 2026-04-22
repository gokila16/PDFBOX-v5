package org.apache.pdfbox.filter;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.filter.RunLengthDecodeFilter;
import org.apache.pdfbox.filter.DecodeResult;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class RunLengthDecodeFilter_decode_Test {

    @Test
    public void decodeHappyPath() throws IOException, URISyntaxException {
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(parameters, result.getParameters());
    }

    @Test
    public void decodeEmptyInputStream() throws IOException {
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        InputStream encoded = new ByteArrayInputStream(new byte[0]);
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(parameters, result.getParameters());
    }

    @Test
    public void decodeInvalidInputStream() throws IOException, URISyntaxException {
        RunLengthDecodeFilter instance = new RunLengthDecodeFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("invalid_file.bin");
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        Assertions.assertThrows(IOException.class, () -> instance.decode(encoded, decoded, parameters, index));
    }
}