package org.apache.pdfbox.filter;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DCTFilter_decode_Test {

    @Test
    public void decodeHappyPath() throws IOException {
        DCTFilter instance = new DCTFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/pdmodel/graphics/image/jpeg.jpg");
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        DecodeOptions options = new DecodeOptions();
        DecodeResult result = instance.decode(encoded, decoded, parameters, index, options);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(((ByteArrayOutputStream) decoded).toByteArray().length > 0);
    }

    @Test
    public void decodeEmptyInputStream() throws IOException {
        DCTFilter instance = new DCTFilter();
        InputStream encoded = new ByteArrayInputStream(new byte[0]);
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        DecodeOptions options = new DecodeOptions();
        Assertions.assertThrows(IOException.class, () -> instance.decode(encoded, decoded, parameters, index, options));
    }

    @Test
    public void decodeInvalidInputStream() throws IOException {
        DCTFilter instance = new DCTFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/filter/PDFBOX-1977.bin");
        OutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        DecodeOptions options = new DecodeOptions();
        Assertions.assertThrows(IOException.class, () -> instance.decode(encoded, decoded, parameters, index, options));
    }
}