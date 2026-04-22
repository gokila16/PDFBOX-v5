package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigProperties_signerLocation_Test {

    @Test
    public void testSignerLocationHappyPath() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        instance.signerLocation("test");
        Assertions.assertEquals("test", instance.signerLocation);
    }

    @Test
    public void testSignerLocationNullInput() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        Assertions.assertThrows(NullPointerException.class, () -> instance.signerLocation((String) null));
    }

    @Test
    public void testSignerLocationEmptyString() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        instance.signerLocation("");
        Assertions.assertEquals("", instance.signerLocation);
    }
}