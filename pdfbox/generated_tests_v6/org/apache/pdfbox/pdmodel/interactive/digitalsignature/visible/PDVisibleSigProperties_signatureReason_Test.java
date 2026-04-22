package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigProperties_signatureReason_Test {

    @Test
    public void signatureReason_happyPath() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        instance.signatureReason("test");
        Assertions.assertEquals("test", instance.signatureReason("test"));
    }

    @Test
    public void signatureReason_nullInput() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        Assertions.assertThrows(NullPointerException.class, () -> instance.signatureReason((String) null));
    }

    @Test
    public void signatureReason_emptyString() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        instance.signatureReason("");
        Assertions.assertEquals("", instance.signatureReason(""));
    }
}