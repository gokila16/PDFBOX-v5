package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.util.Arrays;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StandardSecurityHandler_isUserPassword_0_Test {

    @Test
    void isUserPassword_revision2_callsIsUserPassword234() throws IOException {
        // Setup
        StandardSecurityHandler instance = new StandardSecurityHandler();
        // Corrected parameter initialization to avoid IllegalArgumentException and ArrayIndexOutOfBoundsException
        byte[] password = new byte[32]; // Provide a non-empty array
        Arrays.fill(password, (byte) 'p'); // Fill with dummy data
        byte[] user = new byte[32]; // Provide a non-empty array
        Arrays.fill(user, (byte) 'u'); // Fill with dummy data
        byte[] owner = new byte[32]; // Provide a non-empty array
        Arrays.fill(owner, (byte) 'o'); // Fill with dummy data
        int permissions = 0;
        byte[] id = new byte[16]; // ID array is typically 16 bytes
        Arrays.fill(id, (byte) 'i'); // Fill with dummy data
        int encRevision = 2; // Assuming REVISION_2 is 2
        int keyLengthInBytes = 5; // Corrected: For Revision 2 (40-bit RC4), key length is 5 bytes (40 bits)
        boolean encryptMetadata = false;

        // Method calls
        boolean result = instance.isUserPassword(password, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);

        // Assertions
        Assertions.assertFalse(result); // Assuming default parameters result in an invalid password
    }

    @Test
    void isUserPassword_revision3_callsIsUserPassword234() throws IOException {
        // Setup
        StandardSecurityHandler instance = new StandardSecurityHandler();
        // Corrected parameter initialization to avoid IllegalArgumentException and ArrayIndexOutOfBoundsException
        byte[] password = new byte[32]; // Provide a non-empty array
        Arrays.fill(password, (byte) 'p'); // Fill with dummy data
        byte[] user = new byte[32]; // Provide a non-empty array
        Arrays.fill(user, (byte) 'u'); // Fill with dummy data
        byte[] owner = new byte[32]; // Provide a non-empty array
        Arrays.fill(owner, (byte) 'o'); // Fill with dummy data
        int permissions = 0;
        byte[] id = new byte[16]; // ID array is typically 16 bytes
        Arrays.fill(id, (byte) 'i'); // Fill with dummy data
        int encRevision = 3; // Assuming REVISION_3 is 3
        int keyLengthInBytes = 16; // Corrected: For Revision 3 (128-bit RC4), key length is 16 bytes (128 bits)
        boolean encryptMetadata = false;

        // Method calls
        boolean result = instance.isUserPassword(password, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);

        // Assertions
        Assertions.assertFalse(result); // Assuming default parameters result in an invalid password
    }

    @Test
    void isUserPassword_revision4_callsIsUserPassword234() throws IOException {
        // Setup
        StandardSecurityHandler instance = new StandardSecurityHandler();
        // Corrected parameter initialization to avoid IllegalArgumentException and ArrayIndexOutOfBoundsException
        byte[] password = new byte[32]; // Provide a non-empty array
        Arrays.fill(password, (byte) 'p'); // Fill with dummy data
        byte[] user = new byte[32]; // Provide a non-empty array
        Arrays.fill(user, (byte) 'u'); // Fill with dummy data
        byte[] owner = new byte[32]; // Provide a non-empty array
        Arrays.fill(owner, (byte) 'o'); // Fill with dummy data
        int permissions = 0;
        byte[] id = new byte[16]; // ID array is typically 16 bytes
        Arrays.fill(id, (byte) 'i'); // Fill with dummy data
        int encRevision = 4; // Assuming REVISION_4 is 4
        int keyLengthInBytes = 16; // Corrected: For Revision 4 (128-bit AES), key length is 16 bytes (128 bits)
        boolean encryptMetadata = false;

        // Method calls
        boolean result = instance.isUserPassword(password, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);

        // Assertions
        Assertions.assertFalse(result); // Assuming default parameters result in an invalid password
    }

    @Test
    void isUserPassword_revision5_callsIsUserPassword56() throws IOException {
        // Setup
        StandardSecurityHandler instance = new StandardSecurityHandler();
        // Corrected parameter initialization to avoid ArrayIndexOutOfBoundsException
        byte[] password = new byte[32]; // Provide a non-empty array of sufficient length
        Arrays.fill(password, (byte) 'p'); // Fill with dummy data
        // FIX: The 'user' array needs to be 48 bytes long for Revision 5/6 encryption (U entry is 48 bytes in PDF spec).
        byte[] user = new byte[48]; // Changed from 32 to 48
        Arrays.fill(user, (byte) 'u'); // Fill with dummy data
        byte[] owner = new byte[32]; // Provide a non-empty array
        Arrays.fill(owner, (byte) 'o'); // Fill with dummy data
        int permissions = 0;
        byte[] id = new byte[16]; // ID array is typically 16 bytes
        Arrays.fill(id, (byte) 'i'); // Fill with dummy data
        int encRevision = 5; // Assuming REVISION_5 is 5
        int keyLengthInBytes = 32; // Corrected: For Revision 5 (256-bit AES), key length is 32 bytes (256 bits)
        boolean encryptMetadata = false;

        // Method calls
        boolean result = instance.isUserPassword(password, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);

        // Assertions
        Assertions.assertFalse(result); // Assuming default parameters result in an invalid password
    }

    @Test
    void isUserPassword_revision6_callsIsUserPassword56() throws IOException {
        // Setup
        StandardSecurityHandler instance = new StandardSecurityHandler();
        // Corrected parameter initialization to avoid ArrayIndexOutOfBoundsException
        byte[] password = new byte[32]; // Provide a non-empty array of sufficient length
        Arrays.fill(password, (byte) 'p'); // Fill with dummy data
        // FIX: The 'user' array needs to be 48 bytes long for Revision 5/6 encryption (U entry is 48 bytes in PDF spec).
        byte[] user = new byte[48]; // Changed from 32 to 48
        Arrays.fill(user, (byte) 'u'); // Fill with dummy data
        byte[] owner = new byte[32]; // Provide a non-empty array
        Arrays.fill(owner, (byte) 'o'); // Fill with dummy data
        int permissions = 0;
        byte[] id = new byte[16]; // ID array is typically 16 bytes
        Arrays.fill(id, (byte) 'i'); // Fill with dummy data
        int encRevision = 6; // Assuming REVISION_6 is 6
        int keyLengthInBytes = 32; // Corrected: For Revision 6 (256-bit AES), key length is 32 bytes (256 bits)
        boolean encryptMetadata = false;

        // Method calls
        boolean result = instance.isUserPassword(password, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);

        // Assertions
        Assertions.assertFalse(result); // Assuming default parameters result in an invalid password
    }

    @Test
    void isUserPassword_unknownRevision_throwsIOException() {
        // Setup
        StandardSecurityHandler instance = new StandardSecurityHandler();
        // Corrected parameter initialization to avoid other exceptions before IOException
        byte[] password = new byte[32];
        Arrays.fill(password, (byte) 'p');
        byte[] user = new byte[32];
        Arrays.fill(user, (byte) 'u');
        byte[] owner = new byte[32];
        Arrays.fill(owner, (byte) 'o');
        int permissions = 0;
        byte[] id = new byte[16];
        Arrays.fill(id, (byte) 'i');
        int encRevision = 99; // An arbitrary unknown revision
        int keyLengthInBytes = 32; // Arbitrary valid length to avoid other errors
        boolean encryptMetadata = false;

        // Method calls
        Assertions.assertThrows(IOException.class, () -> instance.isUserPassword(password, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata));
        // Assertions: The assertion verifies that an IOException is thrown.
    }
}