package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.List;

public class PDSeedValueCertificate_addKeyUsage_1_Test {

    @Test
    void addKeyUsage_allOnes_setsCorrectKeyUsage() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        instance.addKeyUsage('1', '1', '1', '1', '1', '1', '1', '1', '1');
        Assertions.assertEquals("111111111", instance.getKeyUsage().get(0));
    }

    @Test
    void addKeyUsage_allZeros_setsCorrectKeyUsage() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        instance.addKeyUsage('0', '0', '0', '0', '0', '0', '0', '0', '0');
        Assertions.assertEquals("000000000", instance.getKeyUsage().get(0));
    }

    @Test
    void addKeyUsage_allXs_setsCorrectKeyUsage() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        instance.addKeyUsage('X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X');
        Assertions.assertEquals("XXXXXXXXX", instance.getKeyUsage().get(0));
    }

    @Test
    void addKeyUsage_mixedValidChars_setsCorrectKeyUsage() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        instance.addKeyUsage('1', '0', 'X', '1', '0', 'X', '1', '0', 'X');
        Assertions.assertEquals("10X10X10X", instance.getKeyUsage().get(0));
    }

    @Test
    void addKeyUsage_invalidChars_appendsAsIs() throws Exception {
        PDSeedValueCertificate instance = new PDSeedValueCertificate();
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            instance.addKeyUsage('a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i');
        });
    }
}