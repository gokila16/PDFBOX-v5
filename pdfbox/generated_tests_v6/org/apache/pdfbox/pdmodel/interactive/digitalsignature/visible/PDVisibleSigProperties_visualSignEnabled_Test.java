package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDVisibleSigProperties_visualSignEnabled_Test {

    @Test
    public void visualSignEnabledTrue() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        PDVisibleSigProperties result = instance.visualSignEnabled(true);
        assertTrue(result.visualSignEnabled(), "The visualSignEnabled property should be true.");
    }

    @Test
    public void visualSignEnabledFalse() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        PDVisibleSigProperties result = instance.visualSignEnabled(false);
        assertFalse(result.visualSignEnabled(), "The visualSignEnabled property should be false.");
    }

    @Test
    public void visualSignEnabledNull() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        assertThrows(NullPointerException.class, () -> instance.visualSignEnabled((Boolean) null));
    }
}