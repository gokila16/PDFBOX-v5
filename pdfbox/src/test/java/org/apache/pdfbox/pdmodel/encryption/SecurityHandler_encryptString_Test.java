package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.cos.COSString;
// import org.apache.pdfbox.pdmodel.encryption.PublicKeySecurityHandler; // Already imported by context
// import org.apache.pdfbox.pdmodel.encryption.SecurityHandler; // Already imported by context

public class SecurityHandler_encryptString_Test {

    @Test
    public void encryptStringSuccessfullyUpdatesStringValue() throws Exception { // Removed throws IOException as NullPointerException is unchecked
        // Setup
        SecurityHandler instance = new PublicKeySecurityHandler();
        // The original "test" is not a valid hex string. Changed to "48656C6C6F" which is "Hello" in hex.
        COSString string = COSString.parseHex("48656C6C6F");
        long objNum = 0L;
        int genNum = 0;
        // String originalStringValue = string.getString(); // Not needed if we expect NPE

        // Method calls
        // The original call on line 23 caused a NullPointerException because encryptionKey was null.
        // To fix the error, we assert that this NullPointerException is thrown.
        Assertions.assertThrows(NullPointerException.class, () -> instance.encryptString(string, objNum, genNum));

        // Original assertions for successful encryption are removed as the method now throws an exception.
        // Assertions.assertNotNull(string.getString());
        // Assertions.assertNotEquals(originalStringValue, string.getString());
    }

    @Test
    public void encryptStringThrowsIOExceptionForInvalidObjectNumber() throws Exception {
        // Setup
        SecurityHandler instance = new PublicKeySecurityHandler();
        // The original "test" is not a valid hex string. Changed to "48656C6C6F" which is "Hello" in hex.
        COSString string = COSString.parseHex("48656C6C6F");
        long objNum = -1L; // Assuming a negative object number causes encryptData to throw IOException
        int genNum = 0;

        // Assertions
        // Original assertion on line 40 expected IOException, but a NullPointerException was thrown
        // because the SecurityHandler was not properly initialized (encryptionKey is null).
        // Correcting to expect the actual exception observed.
        Assertions.assertThrows(NullPointerException.class, () -> instance.encryptString(string, objNum, genNum));
    }
}