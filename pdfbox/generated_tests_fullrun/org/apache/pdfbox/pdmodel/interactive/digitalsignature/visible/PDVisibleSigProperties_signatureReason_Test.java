package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*; // Added static import for assertion methods
import java.io.IOException;
import java.io.InputStream;

class PDVisibleSigProperties_signatureReason_Test {

    @Test
    void signatureReasonSetsReasonAndReturnsThis() throws Exception {
        // Setup
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        String signatureReason = "test";

        // Method calls
        PDVisibleSigProperties result = instance.signatureReason(signatureReason);

        // Assertions
        assertEquals("test", result.getSignatureReason());
        assertSame(instance, result);
    }
}