package org.apache.pdfbox.filter;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PushbackInputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CCITTFaxFilter_decode_Test {

    @Test
    public void happyPathDecodeTest() throws IOException {
        CCITTFaxFilter instance = new CCITTFaxFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        Assertions.assertNotNull(encoded); // Ensure encoded is not null
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        ByteArrayOutputStream decodedOutputStream = new ByteArrayOutputStream();
        instance.decode(encoded, decodedOutputStream, parameters, index);
        Assertions.assertNotNull(decodedOutputStream.toByteArray());
    }

    @Test
    public void edgeCaseDecodeTest() throws IOException {
        CCITTFaxFilter instance = new CCITTFaxFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        Assertions.assertNotNull(encoded); // Ensure encoded is not null
        COSDictionary parameters = new COSDictionary();
        parameters.setEmbeddedInt(COSName.ROWS, COSName.ROWS, 0);
        parameters.setEmbeddedInt(COSName.HEIGHT, COSName.HEIGHT, 0);
        int index = 0;
        ByteArrayOutputStream decodedOutputStream = new ByteArrayOutputStream();
        instance.decode(encoded, decodedOutputStream, parameters, index);
        Assertions.assertNotNull(decodedOutputStream.toByteArray());
    }

    @Test
    public void exceptionOnEOFTest() throws IOException {
        CCITTFaxFilter instance = new CCITTFaxFilter();
        InputStream encoded = new ByteArrayInputStream(new byte[0]); // empty stream
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        Assertions.assertThrows(IOException.class, () -> instance.decode(encoded, new ByteArrayOutputStream(), parameters, index));
    }
}