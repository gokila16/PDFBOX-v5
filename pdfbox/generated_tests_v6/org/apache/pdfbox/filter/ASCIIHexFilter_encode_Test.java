package org.apache.pdfbox.filter;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.util.Hex;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ASCIIHexFilter_encode_Test {

    @Test
    void happyPathEncodeTest() throws IOException {
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream input = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        OutputStream encoded = new ByteArrayOutputStream(); // Using ByteArrayOutputStream to capture output
        COSDictionary parameters = new COSDictionary();
        instance.encode(input, encoded, parameters);
        Assertions.assertNotNull(encoded.toString()); // Check that the output is not null
        Assertions.assertFalse(encoded.toString().isEmpty()); // Check that the output is not empty
    }

    @Test
    void emptyInputStreamTest() throws IOException {
        ASCIIHexFilter instance = new ASCIIHexFilter();
        InputStream input = new ByteArrayInputStream(new byte[0]); // Empty InputStream
        OutputStream encoded = new ByteArrayOutputStream(); // Using ByteArrayOutputStream to capture output
        COSDictionary parameters = new COSDictionary();
        instance.encode(input, encoded, parameters);
        Assertions.assertEquals("", encoded.toString()); // Check that the output is an empty string
    }

    @Test
    void nullInputStreamTest() throws Exception {
        ASCIIHexFilter instance = new ASCIIHexFilter();
        OutputStream encoded = new ByteArrayOutputStream(); // Using ByteArrayOutputStream to capture output
        COSDictionary parameters = new COSDictionary();
        Assertions.assertThrows(NullPointerException.class, () -> instance.encode((InputStream) null, encoded, parameters));
    }
}