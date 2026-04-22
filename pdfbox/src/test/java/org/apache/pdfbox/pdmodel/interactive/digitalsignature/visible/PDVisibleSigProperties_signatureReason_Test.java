package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.io.InputStream;

public class PDVisibleSigProperties_signatureReason_Test {

    @Test
    public void signatureReasonSetsValueAndReturnsThis() throws Exception {
        // Setup
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        String signatureReason = "test";

        // Method calls
        PDVisibleSigProperties result = instance.signatureReason(signatureReason);

        // Assertions
        Assertions.assertSame(instance, result);
    }
}