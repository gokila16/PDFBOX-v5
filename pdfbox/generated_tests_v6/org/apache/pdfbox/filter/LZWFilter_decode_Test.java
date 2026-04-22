package org.apache.pdfbox.filter;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import javax.imageio.stream.MemoryCacheImageOutputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LZWFilter_decode_Test {

    @Test
    public void decodeHappyPath() throws IOException {
        LZWFilter instance = new LZWFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        OutputStream decoded = new MemoryCacheImageOutputStream(new ByteArrayOutputStream());
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(parameters, result.getParameters());
    }

    @Test
    public void decodeEmptyInputStream() throws IOException {
        LZWFilter instance = new LZWFilter();
        InputStream encoded = new ByteArrayInputStream(new byte[0]);
        OutputStream decoded = new MemoryCacheImageOutputStream(new ByteArrayOutputStream());
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        Assertions.assertThrows(EOFException.class, () -> instance.decode(encoded, decoded, parameters, index));
    }

    @Test
    public void decodeWithNullParameters() throws IOException {
        LZWFilter instance = new LZWFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        OutputStream decoded = new MemoryCacheImageOutputStream(new ByteArrayOutputStream());
        int index = 0;
        Assertions.assertThrows(NullPointerException.class, () -> instance.decode(encoded, decoded, (COSDictionary) null, index));
    }
}