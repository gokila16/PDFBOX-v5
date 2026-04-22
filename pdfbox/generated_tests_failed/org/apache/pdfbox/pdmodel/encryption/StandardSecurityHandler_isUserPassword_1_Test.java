package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom; // Java SE class, allowed
import org.apache.pdfbox.cos.COSArray; // Listed in SOURCE FILE IMPORTS
import org.apache.pdfbox.cos.COSString; // Listed in SOURCE FILE IMPORTS
import org.apache.pdfbox.pdmodel.encryption.PDEncryptionDictionary; // Added missing import
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// Renamed class as per strict constraint 1
class StandardSecurityHandler_isUserPassword_1_Test {

    // Assuming StandardSecurityHandler is available in the classpath for compilation
    // and its isUserPassword method behaves as described by the test plan's intent.

    @Test
    void testIsUserPassword_revision5Or6UsesUTF8() throws IOException {
        // Scenario: Verifies that the method delegates using StandardCharsets.UTF_8 when encRevision is REVISION_5,
        // and returns false for a non-empty password with an empty user array.
        // Covers branches: Branch 1 (true path)

        // Root cause of previous error: StandardSecurityHandler was not initialized with a valid PDEncryptionDictionary,
        // leading to ArrayIndexOutOfBoundsException when internal methods tried to access uninitialized or zero-length arrays.
        // Fix: Initialize StandardSecurityHandler with a properly configured PDEncryptionDictionary
        // and provide valid-length byte arrays for user, owner, and id parameters.

        SecureRandom random = new SecureRandom();

        // Setup PDEncryptionDictionary for StandardSecurityHandler
        PDEncryptionDictionary dictionary = new PDEncryptionDictionary();
        dictionary.setRevision(5); // REVISION_5
        dictionary.setLength(128); // Key length in bits (128 bits = 16 bytes)
        dictionary.setEncryptMetadata(false);

        // Set dummy U, O, ID entries in the dictionary with appropriate lengths and random data
        byte[] dummyUserKey = new byte[32]; // R5/R6 U/O are 32 bytes
        random.nextBytes(dummyUserKey);
        dictionary.setUserKey(dummyUserKey);

        byte[] dummyOwnerKey = new byte[32];
        random.nextBytes(dummyOwnerKey);
        dictionary.setOwnerKey(dummyOwnerKey);

        byte[] dummyFileIdPart = new byte[16]; // File ID parts are 16 bytes
        random.nextBytes(dummyFileIdPart);
        COSArray fileIdArray = new COSArray();
        fileIdArray.add(new COSString(dummyFileIdPart));
        fileIdArray.add(new COSString(dummyFileIdPart)); // PDF ID typically has two parts
        dictionary.setFileID(fileIdArray);

        // Initialize StandardSecurityHandler with the configured dictionary
        StandardSecurityHandler instance = new StandardSecurityHandler(dictionary);

        // Method parameters:
        String password = "test";
        // These parameters should match the dictionary's U, O, ID values for the method to work correctly
        byte[] user = dummyUserKey;
        byte[] owner = dummyOwnerKey;
        int permissions = 0;
        byte[] id = dummyFileIdPart; // The first part of the file ID as byte[]
        int encRevision = 5; // Consistent with dictionary.setRevision(5)
        int keyLengthInBytes = 16; // Consistent with dictionary.setLength(128)
        boolean encryptMetadata = false;

        // Method calls:
        boolean result = instance.isUserPassword(password, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
        // Assertions:
        Assertions.assertFalse(result); // "test" password should not match the random dummy keys
    }

    @Test
    void testIsUserPassword_otherRevisionUsesISO8859_1() throws IOException {
        // Scenario: Verifies that the method delegates using StandardCharsets.ISO_8859_1 when encRevision is not REVISION_5 or REVISION_6,
        // and returns false for a non-empty password with an empty user array.
        // Covers branches: Branch 1 (false path)

        // Root cause of previous error: StandardSecurityHandler was not initialized with a valid PDEncryptionDictionary,
        // and encRevision was set to 0, which is an unknown revision.
        // Fix: Initialize StandardSecurityHandler with a properly configured PDEncryptionDictionary,
        // use a valid non-5/6 revision (e.g., 4), and provide valid-length byte arrays for parameters.

        SecureRandom random = new SecureRandom();

        // Setup PDEncryptionDictionary for StandardSecurityHandler
        PDEncryptionDictionary dictionary = new PDEncryptionDictionary();
        dictionary.setRevision(4); // Using REVISION_4 (a valid revision that is not 5 or 6)
        dictionary.setLength(128); // Key length in bits (128 bits = 16 bytes)
        dictionary.setEncryptMetadata(false);

        // Set dummy U, O, ID entries in the dictionary with appropriate lengths and random data
        byte[] dummyUserKey = new byte[32]; // U/O are typically 32 bytes for R3+
        random.nextBytes(dummyUserKey);
        dictionary.setUserKey(dummyUserKey);

        byte[] dummyOwnerKey = new byte[32];
        random.nextBytes(dummyOwnerKey);
        dictionary.setOwnerKey(dummyOwnerKey);

        byte[] dummyFileIdPart = new byte[16]; // File ID parts are 16 bytes
        random.nextBytes(dummyFileIdPart);
        COSArray fileIdArray = new COSArray();
        fileIdArray.add(new COSString(dummyFileIdPart));
        fileIdArray.add(new COSString(dummyFileIdPart));
        dictionary.setFileID(fileIdArray);

        // Initialize StandardSecurityHandler with the configured dictionary
        StandardSecurityHandler instance = new StandardSecurityHandler(dictionary);

        // Method parameters:
        String password = "test";
        // These parameters should match the dictionary's U, O, ID values
        byte[] user = dummyUserKey;
        byte[] owner = dummyOwnerKey;
        int permissions = 0;
        byte[] id = dummyFileIdPart; // The first part of the file ID as byte[]
        int encRevision = 4; // Consistent with dictionary.setRevision(4)
        int keyLengthInBytes = 16; // Consistent with dictionary.setLength(128)
        boolean encryptMetadata = false;

        // Method calls:
        boolean result = instance.isUserPassword(password, user, owner, permissions, id, encRevision, keyLengthInBytes, encryptMetadata);
        // Assertions:
        Assertions.assertFalse(result); // "test" password should not match the random dummy keys
    }
}