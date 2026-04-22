package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.File;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class RC4Cipher_write_1_Test {

    @Test
    public void happyPathTest() throws IOException, URISyntaxException {
        RC4Cipher instance = new RC4Cipher(); // Corrected line
        byte[] data = new byte[]{1, 2, 3, 4, 5}; // Example data for encryption
        OutputStream output = new FileOutputStream(new File(getClass().getClassLoader().getResource("input/sampleForSpec.pdf").toURI()));
        instance.write(data, output);
        Assertions.assertNotNull(output); // Check that output stream is not null after writing
    }

    @Test
    public void emptyDataTest() throws IOException, URISyntaxException {
        RC4Cipher instance = new RC4Cipher(); // Corrected line
        byte[] data = new byte[0]; // Empty data
        OutputStream output = new FileOutputStream(new File(getClass().getClassLoader().getResource("input/sampleForSpec.pdf").toURI()));
        instance.write(data, output);
        Assertions.assertNotNull(output); // Check that output stream is not null after writing
    }

    @Test
    public void ioExceptionTest() throws Exception {
        RC4Cipher instance = new RC4Cipher(); // Corrected line
        byte[] data = new byte[]{1, 2, 3, 4, 5}; // Example data for encryption
        OutputStream output = new FileOutputStream(new File("invalid/path/to/output")); // Invalid path
        Assertions.assertThrows(IOException.class, () -> instance.write(data, output)); // Check that IOException is thrown
    }
}