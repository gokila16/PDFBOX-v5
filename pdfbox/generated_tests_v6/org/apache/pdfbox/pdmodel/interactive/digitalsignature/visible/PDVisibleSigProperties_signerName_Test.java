package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDVisibleSigProperties_signerName_Test {

    @Test
    public void signerNameHappyPath() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        assertEquals("test", instance.signerName("test").getSignerName());
    }

    @Test
    public void signerNameNullInput() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        assertThrows(NullPointerException.class, () -> instance.signerName((String) null));
    }

    @Test
    public void signerNameEmptyString() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        assertEquals("", instance.signerName("").getSignerName());
    }
}