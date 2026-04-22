package org.apache.pdfbox.filter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream; // Added import for ByteArrayInputStream
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class CryptFilter_decode_Test {

    @Test
    void decodeWithNullEncryptionName() throws IOException {
        CryptFilter instance = new CryptFilter();
        // Fix: Replaced getResourceAsStream with ByteArrayInputStream to avoid NullPointerException
        InputStream encoded = new ByteArrayInputStream(new byte[]{1, 2, 3, 4}); 
        ByteArrayOutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;

        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        Assertions.assertNotNull(result);

        if (encoded != null) {
            encoded.close();
        }
        if (decoded != null) {
            decoded.close();
        }

        // Fix: Replaced getResourceAsStream with ByteArrayInputStream for the second call
        InputStream encodedForAssert = new ByteArrayInputStream(new byte[]{5, 6, 7, 8});
        ByteArrayOutputStream decodedForAssert = new ByteArrayOutputStream();
        Assertions.assertDoesNotThrow(() -> instance.decode(encodedForAssert, decodedForAssert, parameters, index));

        if (encodedForAssert != null) {
            encodedForAssert.close();
        }
        if (decodedForAssert != null) {
            decodedForAssert.close();
        }
    }

    @Test
    void decodeWithIdentityEncryptionName() throws IOException {
        CryptFilter instance = new CryptFilter();
        // Fix: Replaced getResourceAsStream with ByteArrayInputStream to avoid NullPointerException
        InputStream encoded = new ByteArrayInputStream(new byte[]{1, 2, 3, 4});
        ByteArrayOutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        parameters.setItem(COSName.NAME, COSName.IDENTITY);
        int index = 0;

        DecodeResult result = instance.decode(encoded, decoded, parameters, index);
        Assertions.assertNotNull(result);

        if (encoded != null) {
            encoded.close();
        }
        if (decoded != null) {
            decoded.close();
        }

        // Fix: Replaced getResourceAsStream with ByteArrayInputStream for the second call
        InputStream encodedForAssert = new ByteArrayInputStream(new byte[]{5, 6, 7, 8});
        ByteArrayOutputStream decodedForAssert = new ByteArrayOutputStream();
        Assertions.assertDoesNotThrow(() -> instance.decode(encodedForAssert, decodedForAssert, parameters, index));

        if (encodedForAssert != null) {
            encodedForAssert.close();
        }
        if (decodedForAssert != null) {
            decodedForAssert.close();
        }
    }

    @Test
    void decodeWithUnsupportedEncryptionName() throws IOException {
        CryptFilter instance = new CryptFilter();
        // Fix: Replaced getResourceAsStream with ByteArrayInputStream for consistency
        InputStream encoded = new ByteArrayInputStream(new byte[]{1, 2, 3, 4});
        ByteArrayOutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        parameters.setItem(COSName.NAME, COSName.NAME);
        int index = 0;

        IOException thrownException = Assertions.assertThrows(IOException.class, () -> instance.decode(encoded, decoded, parameters, index));
        Assertions.assertTrue(thrownException.getMessage().contains("Unsupported crypt filter"));

        if (encoded != null) {
            encoded.close();
        }
        if (decoded != null) {
            decoded.close();
        }
    }
}