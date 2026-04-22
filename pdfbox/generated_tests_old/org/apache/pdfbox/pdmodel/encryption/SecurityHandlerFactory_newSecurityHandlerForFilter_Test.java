package org.apache.pdfbox.pdmodel.encryption;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class SecurityHandlerFactory_newSecurityHandlerForFilter_Test {

    @Test
    void testNewSecurityHandlerForFilter_WithValidFilterName_ReturnsSecurityHandler() {
        // Arrange
        SecurityHandlerFactory securityHandlerFactory = new SecurityHandlerFactory(); // Direct instantiation
        String validFilterName = "Standard"; // Assuming "Standard" is a valid filter name

        // Act
        SecurityHandler<ProtectionPolicy> securityHandler = securityHandlerFactory.newSecurityHandlerForFilter(validFilterName);

        // Assert
        assertNotNull(securityHandler, "Expected a non-null SecurityHandler for valid filter name");
    }

    @Test
    void testNewSecurityHandlerForFilter_WithInvalidFilterName_ReturnsNull() {
        // Arrange
        SecurityHandlerFactory securityHandlerFactory = new SecurityHandlerFactory(); // Direct instantiation
        String invalidFilterName = "NonExistentFilter";

        // Act
        SecurityHandler<ProtectionPolicy> securityHandler = securityHandlerFactory.newSecurityHandlerForFilter(invalidFilterName);

        // Assert
        assertNull(securityHandler, "Expected null SecurityHandler for invalid filter name");
    }
}