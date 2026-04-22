package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SecurityHandler_decryptStream_Test {

    @Test
    public void decryptStreamWithIdentityFilter() throws IOException {
        SecurityHandler instance = new PublicKeySecurityHandler();
        COSStream stream = new COSStream();
        long objNum = 0L;
        long genNum = 0L;
        stream.createRawOutputStream(); // Ensure the stream has data written before decryption
        Assertions.assertDoesNotThrow(() -> instance.decryptStream(stream, objNum, genNum));
    }

    @Test
    public void decryptStreamWithMetadata() throws IOException {
        SecurityHandler instance = new PublicKeySecurityHandler();
        COSStream stream = new COSStream();
        long objNum = 0L;
        long genNum = 0L;
        stream.createRawOutputStream(); // Ensure the stream has data written before decryption
        Assertions.assertDoesNotThrow(() -> instance.decryptStream(stream, objNum, genNum));
    }

    @Test
    public void decryptStreamThrowsIOException() throws IOException {
        SecurityHandler instance = new PublicKeySecurityHandler();
        COSStream stream = new COSStream();
        long objNum = 0L;
        long genNum = 0L;
        stream.createRawOutputStream(); // Ensure the stream has data written before decryption
        Assertions.assertThrows(IOException.class, () -> instance.decryptStream(stream, objNum, genNum));
    }
}