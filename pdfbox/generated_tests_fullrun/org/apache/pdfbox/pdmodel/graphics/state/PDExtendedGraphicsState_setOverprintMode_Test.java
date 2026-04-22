package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;

public class PDExtendedGraphicsState_setOverprintMode_Test {

    @Test
    public void setOverprintModeWithNull() throws Exception {
        // Setup: PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        // Method calls: instance.setOverprintMode((Integer) null);
        // Assertions: Assertions.assertDoesNotThrow(() -> instance.setOverprintMode((Integer) null));
        Assertions.assertDoesNotThrow(() -> instance.setOverprintMode((Integer) null));
    }

    @Test
    public void setOverprintModeWithNonNullValue() throws Exception {
        // Setup: PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        // Method calls: instance.setOverprintMode(0);
        // Assertions: Assertions.assertDoesNotThrow(() -> instance.setOverprintMode(0));
        Assertions.assertDoesNotThrow(() -> instance.setOverprintMode(0));
    }
}