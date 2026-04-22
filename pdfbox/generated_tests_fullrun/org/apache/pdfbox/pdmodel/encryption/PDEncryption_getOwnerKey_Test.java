package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDEncryption_getOwnerKey_Test
{
    // Assuming PDEncryption has a protected or package-private dictionary field
    // and a public setRevision method for testing purposes as per the plan's assumptions.
    // For a real scenario, reflection or a test-specific subclass might be needed
    // if these fields/methods are not accessible.

    @Test
    public void getOwnerKey_noOwnerEntryReturnsNull() throws IOException
    {
        COSDictionary dictionary = new COSDictionary();
        PDEncryption instance = new PDEncryption(dictionary);

        byte[] result = instance.getOwnerKey();

        Assertions.assertNull(result);
    }

    @Test
    public void getOwnerKey_revisionLessThanOrEqualToFourReturns32Bytes() throws IOException
    {
        COSDictionary dictionary = new COSDictionary();
        byte[] originalBytes = "shortkey".getBytes(StandardCharsets.ISO_8859_1);
        COSString ownerString = new COSString(originalBytes);
        dictionary.setItem(COSName.O, ownerString);
        PDEncryption instance = new PDEncryption(dictionary);
        instance.setRevision(4);

        byte[] result = instance.getOwnerKey();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(32, result.length);
        byte[] expected = Arrays.copyOf(originalBytes, 32);
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    public void getOwnerKey_revisionFiveReturns48Bytes() throws IOException
    {
        COSDictionary dictionary = new COSDictionary();
        byte[] originalBytes = "mediumkey_length_between_32_and_48".getBytes(StandardCharsets.ISO_8859_1);
        COSString ownerString = new COSString(originalBytes);
        dictionary.setItem(COSName.O, ownerString);
        PDEncryption instance = new PDEncryption(dictionary);
        instance.setRevision(5);

        byte[] result = instance.getOwnerKey();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(48, result.length);
        byte[] expected = Arrays.copyOf(originalBytes, 48);
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    public void getOwnerKey_revisionSixReturns48Bytes() throws IOException
    {
        COSDictionary dictionary = new COSDictionary();
        byte[] originalBytes = "mediumkey_length_between_32_and_48".getBytes(StandardCharsets.ISO_8859_1);
        COSString ownerString = new COSString(originalBytes);
        dictionary.setItem(COSName.O, ownerString);
        PDEncryption instance = new PDEncryption(dictionary);
        instance.setRevision(6);

        byte[] result = instance.getOwnerKey();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(48, result.length);
        byte[] expected = Arrays.copyOf(originalBytes, 48);
        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    public void getOwnerKey_revisionGreaterThanSixReturnsOriginalBytes() throws IOException
    {
        COSDictionary dictionary = new COSDictionary();
        byte[] originalBytes = "longkey_longer_than_48_bytes_to_test_no_copy_of_length".getBytes(StandardCharsets.ISO_8859_1);
        COSString ownerString = new COSString(originalBytes);
        dictionary.setItem(COSName.O, ownerString);
        PDEncryption instance = new PDEncryption(dictionary);
        instance.setRevision(7);

        byte[] result = instance.getOwnerKey();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(originalBytes.length, result.length);
        Assertions.assertArrayEquals(originalBytes, result);
    }
}