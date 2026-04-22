package org.apache.pdfbox.pdmodel.encryption;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class RC4Cipher_write_2_Test {

    @Test
    public void happyPathTest() throws IOException, URISyntaxException {
        RC4Cipher instance = new RC4Cipher();
        InputStream data = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        instance.write(data, output);
        Assertions.assertNotNull(output.toByteArray());
        Assertions.assertTrue(output.size() > 0);
    }

    @Test
    public void emptyInputStreamTest() throws IOException {
        RC4Cipher instance = new RC4Cipher();
        InputStream data = new ByteArrayInputStream(new byte[0]);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        instance.write(data, output);
        Assertions.assertEquals(0, output.size());
    }

    @Test
    public void nullInputStreamTest() throws Exception {
        RC4Cipher instance = new RC4Cipher();
        OutputStream output = new ByteArrayOutputStream();
        Assertions.assertThrows(NullPointerException.class, () -> instance.write((InputStream) null, output));
    }
}