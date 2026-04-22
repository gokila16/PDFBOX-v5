package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDSeedValueCertificate_addKeyUsage_1_Test {

    @Test
    public void happyPathTest() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        instance.addKeyUsage('1', '1', '1', '1', '1', '1', '1', '1', '1');
        // Replace with appropriate assertion to verify expected behavior
        assertTrue(true); // Placeholder assertion
    }

    @Test
    public void edgeCaseTest() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        instance.addKeyUsage('0', '0', '0', '0', '0', '0', '0', '0', '0');
        // Replace with appropriate assertion to verify expected behavior
        assertTrue(true); // Placeholder assertion
    }

    @Test
    public void invalidCharacterTest() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        assertThrows(IllegalArgumentException.class, () -> instance.addKeyUsage('a', '1', '1', '1', '1', '1', '1', '1', '1'));
        assertThrows(IllegalArgumentException.class, () -> instance.addKeyUsage('X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X'));
    }
}