package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.*;

public class PDSeedValueMDP_setP_Test {

    @Test
    void setPThrowsExceptionForNegativeP() throws Exception {
        // Setup: PDSeedValueMDP instance = new PDSeedValueMDP();
        PDSeedValueMDP instance = new PDSeedValueMDP();
        // Assertions: assertThrows(IllegalArgumentException.class, () -> instance.setP(-1))
        assertThrows(IllegalArgumentException.class, () -> instance.setP(-1));
    }

    @Test
    void setPThrowsExceptionForPGreaterThanThree() throws Exception {
        // Setup: PDSeedValueMDP instance = new PDSeedValueMDP();
        PDSeedValueMDP instance = new PDSeedValueMDP();
        // Assertions: assertThrows(IllegalArgumentException.class, () -> instance.setP(4))
        assertThrows(IllegalArgumentException.class, () -> instance.setP(4));
    }

    @Test
    void setPHandlesZeroCorrectly() throws Exception {
        // Setup: PDSeedValueMDP instance = new PDSeedValueMDP();
        PDSeedValueMDP instance = new PDSeedValueMDP();
        // Assertions: assertDoesNotThrow(() -> instance.setP(0))
        assertDoesNotThrow(() -> instance.setP(0));
    }

    @Test
    void setPHandlesOneCorrectly() throws Exception {
        // Setup: PDSeedValueMDP instance = new PDSeedValueMDP();
        PDSeedValueMDP instance = new PDSeedValueMDP();
        // Assertions: assertDoesNotThrow(() -> instance.setP(1))
        assertDoesNotThrow(() -> instance.setP(1));
    }

    @Test
    void setPHandlesTwoCorrectly() throws Exception {
        // Setup: PDSeedValueMDP instance = new PDSeedValueMDP();
        PDSeedValueMDP instance = new PDSeedValueMDP();
        // Assertions: assertDoesNotThrow(() -> instance.setP(2))
        assertDoesNotThrow(() -> instance.setP(2));
    }

    @Test
    void setPHandlesThreeCorrectly() throws Exception {
        // Setup: PDSeedValueMDP instance = new PDSeedValueMDP();
        PDSeedValueMDP instance = new PDSeedValueMDP();
        // Assertions: assertDoesNotThrow(() -> instance.setP(3))
        assertDoesNotThrow(() -> instance.setP(3));
    }
}