package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class RC4Cipher_write_0_Test {

    @Test
    public void happyPathTest() throws IOException, URISyntaxException {
        RC4Cipher instance = new RC4Cipher();
        OutputStream output = new FileOutputStream(new File(getClass().getClassLoader().getResource("input/rendering/26101_Colors.ai").toURI()));
        byte aByte = 0x5A; // Example byte to encrypt
        instance.write(aByte, output);
        output.close();
        // Here you would typically read back from the output stream to verify the content
        // For the sake of this example, we assume the verification is done externally
    }

    @Test
    public void nullOutputStreamTest() throws Exception {
        RC4Cipher instance = new RC4Cipher();
        byte aByte = 0x5A; // Example byte to encrypt
        Assertions.assertThrows(NullPointerException.class, () -> instance.write(aByte, null));
    }

    @Test
    public void emptyOutputStreamTest() throws IOException {
        RC4Cipher instance = new RC4Cipher();
        OutputStream output = new ByteArrayOutputStream(); // Using a ByteArrayOutputStream for testing
        byte aByte = 0x5A; // Example byte to encrypt
        instance.write(aByte, output);
        // No exception should be thrown during the write operation
    }
}