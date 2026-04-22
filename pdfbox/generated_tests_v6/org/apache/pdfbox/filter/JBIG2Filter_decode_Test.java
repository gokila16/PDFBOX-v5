package org.apache.pdfbox.filter;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class JBIG2Filter_decode_Test {

    @Test
    void decodeHappyPath() throws IOException {
        JBIG2Filter instance = new JBIG2Filter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        DecodeOptions options = new DecodeOptions();
        DecodeResult result = instance.decode(encoded, new ByteArrayOutputStream(), parameters, index, options);
        assertNotNull(result);
    }

    @Test
    void decodeWithNullEncodedInput() throws Exception {
        JBIG2Filter instance = new JBIG2Filter();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        DecodeOptions options = new DecodeOptions();
        assertThrows(IllegalArgumentException.class, () -> instance.decode((InputStream) null, new ByteArrayOutputStream(), parameters, index, options));
    }

    @Test
    void decodeWithInvalidImage() throws IOException {
        JBIG2Filter instance = new JBIG2Filter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/filter/PDFBOX-1977.bin");
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        DecodeOptions options = new DecodeOptions();
        assertThrows(IOException.class, () -> instance.decode(encoded, new ByteArrayOutputStream(), parameters, index, options));
    }
}