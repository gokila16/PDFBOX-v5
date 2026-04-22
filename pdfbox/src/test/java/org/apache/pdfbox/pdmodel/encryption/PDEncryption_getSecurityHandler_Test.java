package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.encryption.PDEncryption;

public class PDEncryption_getSecurityHandler_Test {

    @Test
    public void getSecurityHandlerThrowsIOExceptionWhenNull() throws Exception {
        PDEncryption instance = new PDEncryption();
        Assertions.assertThrows(IOException.class, () -> instance.getSecurityHandler());
    }
}