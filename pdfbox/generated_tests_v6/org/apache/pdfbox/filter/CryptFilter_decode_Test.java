package org.apache.pdfbox.filter;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CryptFilter_decode_Test {

    @Test
    public void decodeWithIdentityFilter() throws IOException {
        CryptFilter instance = new CryptFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        DecodeResult result = instance.decode(encoded, new ByteArrayOutputStream(), parameters, index);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(parameters, result.getParameters());
    }

    @Test
    public void decodeWithNullEncryptionName() throws IOException {
        CryptFilter instance = new CryptFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        COSDictionary parameters = new COSDictionary();
        parameters.setItem(COSName.NAME, (COSName) null); // Set encryption name to null
        int index = 0;
        DecodeResult result = instance.decode(encoded, new ByteArrayOutputStream(), parameters, index);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(parameters, result.getParameters());
    }

    @Test
    public void decodeWithUnsupportedEncryptionName() throws IOException {
        CryptFilter instance = new CryptFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        COSDictionary parameters = new COSDictionary();
        parameters.setItem(COSName.NAME, new COSName("UnsupportedEncryption")); // Set an unsupported encryption name
        int index = 0;
        Assertions.assertThrows(IOException.class, () -> instance.decode(encoded, new ByteArrayOutputStream(), parameters, index));
    }
}