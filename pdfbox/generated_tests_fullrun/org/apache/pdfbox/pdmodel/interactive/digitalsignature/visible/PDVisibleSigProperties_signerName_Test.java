package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigProperties_signerName_Test {

    @Test
    public void shouldSetSignerNameAndReturnThis() throws Exception {
        // Setup:
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        String signerName = "test";

        // Method calls:
        PDVisibleSigProperties result = instance.signerName(signerName);

        // Assertions:
        Assertions.assertSame(instance, result);
    }
}