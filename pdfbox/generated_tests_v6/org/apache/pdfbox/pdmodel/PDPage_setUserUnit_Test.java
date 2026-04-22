package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPage_setUserUnit_Test {

    private final PDPage page = new PDPage(); // This line needs to be corrected

    @Test
    public void testSetUserUnitValidInput() throws Exception {
        Assertions.assertDoesNotThrow(() -> page.setUserUnit(1.0f));
    }

    @Test
    public void testSetUserUnitZeroInput() throws Exception {
        Assertions.assertThrows(IllegalArgumentException.class, () -> page.setUserUnit(0.0f));
    }

    @Test
    public void testSetUserUnitNegativeInput() throws Exception {
        Assertions.assertThrows(IllegalArgumentException.class, () -> page.setUserUnit(-1.0f));
    }
}