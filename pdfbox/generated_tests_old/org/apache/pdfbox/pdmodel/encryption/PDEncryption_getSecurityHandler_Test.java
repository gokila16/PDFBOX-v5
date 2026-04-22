package org.apache.pdfbox.pdmodel.encryption;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDEncryption_getSecurityHandler_Test {

    private PDEncryption pdEncryption;

    @BeforeEach
    void setUp() {
        pdEncryption = new PDEncryption();
    }

    @Test
    void testGetSecurityHandlerThrowsIOExceptionWhenSecurityHandlerIsNull() {
        // Arrange
        // Ensure that the securityHandler is null
        pdEncryption.setSecurityHandler(null);

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            pdEncryption.getSecurityHandler();
        });

        // Verify the exception message
        assertEquals("No security handler for filter " + pdEncryption.getFilter(), exception.getMessage());
    }

    @Test
    void testGetSecurityHandlerReturnsSecurityHandlerWhenAvailable() throws IOException {
        // Arrange
        SecurityHandler<ProtectionPolicy> expectedSecurityHandler = new SecurityHandler<ProtectionPolicy>() {
            @Override
            public void prepareForDecryption(PDEncryption encryption, COSArray parameters, DecryptionMaterial material) {
                // No implementation needed for this test
            }
        };
        pdEncryption.setSecurityHandler(expectedSecurityHandler);

        // Act
        SecurityHandler<ProtectionPolicy> actualSecurityHandler = pdEncryption.getSecurityHandler();

        // Assert
        assertEquals(expectedSecurityHandler, actualSecurityHandler);
    }
}