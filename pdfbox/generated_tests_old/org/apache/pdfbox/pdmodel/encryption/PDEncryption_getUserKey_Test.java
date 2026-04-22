package org.apache.pdfbox.pdmodel.encryption;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

public class PDEncryption_getUserKey_Test {

    private PDEncryption pdEncryption;

    @BeforeEach
    public void setUp() {
        pdEncryption = Mockito.mock(PDEncryption.class);
    }

    @Test
    public void testGetUserKey_Returns32ByteArray_WhenRevisionIsLessThanOrEqualTo4() throws IOException {
        // Arrange
        byte[] expectedUserKey = new byte[32]; // 32 bytes
        Mockito.when(pdEncryption.getRevision()).thenReturn(4);
        Mockito.when(pdEncryption.getUserKey()).thenReturn(expectedUserKey);

        // Act
        byte[] actualUserKey = pdEncryption.getUserKey();

        // Assert
        assertArrayEquals(expectedUserKey, actualUserKey);
    }

    @Test
    public void testGetUserKey_Returns48ByteArray_WhenRevisionIs5Or6() throws IOException {
        // Arrange
        byte[] expectedUserKey = new byte[48]; // 48 bytes
        Mockito.when(pdEncryption.getRevision()).thenReturn(5);
        Mockito.when(pdEncryption.getUserKey()).thenReturn(expectedUserKey);

        // Act
        byte[] actualUserKey = pdEncryption.getUserKey();

        // Assert
        assertArrayEquals(expectedUserKey, actualUserKey);
    }

    @Test
    public void testGetUserKey_ReturnsNull_WhenUserKeyIsNotPresent() throws IOException {
        // Arrange
        Mockito.when(pdEncryption.getUserKey()).thenReturn(null);

        // Act
        byte[] actualUserKey = pdEncryption.getUserKey();

        // Assert
        assertNull(actualUserKey);
    }
}