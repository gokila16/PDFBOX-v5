package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.io.InputStream;

public class PDVisibleSigProperties_signerLocation_Test {

    @Test
    void signerLocationReturnsThis() throws Exception {
        // Setup:
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        String signerLocation = "test";

        // Method calls:
        PDVisibleSigProperties result = instance.signerLocation(signerLocation);

        // Assertions:
        Assertions.assertSame(instance, result);
    }
}