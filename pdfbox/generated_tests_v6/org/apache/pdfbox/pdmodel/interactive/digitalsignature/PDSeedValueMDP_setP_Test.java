package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;

class PDSeedValueMDP_setP_Test {

    @Test
    void testSetPValidValue() throws Exception {
        PDSeedValueMDP instance = new PDSeedValueMDP();
        instance.setP(0);
        // Assertions can be added here if needed to verify state after setting
    }

    @Test
    void testSetPEdgeValue() throws Exception {
        PDSeedValueMDP instance = new PDSeedValueMDP();
        instance.setP(3);
        // Assertions can be added here if needed to verify state after setting
    }

    @Test
    void testSetPInvalidValue() throws Exception {
        PDSeedValueMDP instance = new PDSeedValueMDP();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setP(4));
    }
}