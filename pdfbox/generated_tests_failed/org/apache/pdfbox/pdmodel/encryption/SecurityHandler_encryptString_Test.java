package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import org.apache.pdfbox.cos.COSString;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

public class SecurityHandler_encryptString_Test {

    @Test
    void encryptStringSuccessfullyEncryptsContent() throws IOException {
        // Setup
        SecurityHandler instance = new PublicKeySecurityHandler();
        COSString string = COSString.parseHex("48656C6C6F"); // Corrected: "test" is not a valid hex string. "48656C6C6F" decodes to "Hello".
        long objNum = 0L;
        int genNum = 0;
        String initialStringValue = string.getString();

        // Method calls
        instance.encryptString(string, objNum, genNum);

        // Assertions
        assertNotNull(string.getString());
        assertNotEquals(initialStringValue, string.getString());
    }
}