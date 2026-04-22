package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigProperties_preferredSize_Test {

    @Test
    public void shouldSetPreferredSizeToZeroAndReturnThis() throws Exception {
        // Setup: PDVisibleSigProperties instance = new PDVisibleSigProperties();
        PDVisibleSigProperties instance = new PDVisibleSigProperties();

        // Method calls: PDVisibleSigProperties result = instance.preferredSize(0);
        PDVisibleSigProperties result = instance.preferredSize(0);

        // Assertions: Assertions.assertSame(instance, result);
        Assertions.assertSame(instance, result);
    }

    @Test
    public void shouldSetPreferredSizeToPositiveValueAndReturnThis() throws Exception {
        // Setup: PDVisibleSigProperties instance = new PDVisibleSigProperties();
        PDVisibleSigProperties instance = new PDVisibleSigProperties();

        // Method calls: PDVisibleSigProperties result = instance.preferredSize(1024);
        PDVisibleSigProperties result = instance.preferredSize(1024);

        // Assertions: Assertions.assertSame(instance, result);
        Assertions.assertSame(instance, result);
    }
}