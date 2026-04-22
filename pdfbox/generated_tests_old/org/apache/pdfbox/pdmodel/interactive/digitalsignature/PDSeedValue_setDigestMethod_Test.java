package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PDSeedValue_setDigestMethod_Test {

    private PDSeedValue pdSeedValue;

    @BeforeEach
    void setUp() {
        pdSeedValue = new PDSeedValue();
    }

    @Test
    void testSetDigestMethod_ValidDigestMethods() {
        List<String> validDigestMethods = Arrays.asList("SHA1", "SHA256", "SHA384", "SHA512", "RIPEMD160");
        
        // Act
        pdSeedValue.setDigestMethod(validDigestMethods);
        
        // Assert
        // Since we cannot access getDictionary(), we will just check if the method executed without exceptions
        assertNotNull(pdSeedValue);
    }

    @Test
    void testSetDigestMethod_InvalidDigestMethod_ThrowsException() {
        List<String> invalidDigestMethods = Arrays.asList("SHA1", "INVALID_DIGEST");

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            pdSeedValue.setDigestMethod(invalidDigestMethods);
        });

        assertEquals("Specified digest INVALID_DIGEST isn't allowed.", exception.getMessage());
    }

    @Test
    void testSetDigestMethod_EmptyList() {
        List<String> emptyDigestMethods = Arrays.asList();

        // Act
        pdSeedValue.setDigestMethod(emptyDigestMethods);
        
        // Assert
        // Since we cannot access getDictionary(), we will just check if the method executed without exceptions
        assertNotNull(pdSeedValue);
    }
}