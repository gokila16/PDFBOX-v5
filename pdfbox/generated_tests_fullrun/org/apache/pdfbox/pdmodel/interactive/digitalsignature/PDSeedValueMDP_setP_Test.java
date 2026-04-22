package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.lang.IllegalArgumentException;

public class PDSeedValueMDP_setP_Test {

    @Test
    void setP_invalidValue_lessThanZero_throwsException() {
        PDSeedValueMDP instance = new PDSeedValueMDP();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setP(-1));
    }

    @Test
    void setP_invalidValue_greaterThanThree_throwsException() {
        PDSeedValueMDP instance = new PDSeedValueMDP();
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setP(4));
    }

    @Test
    void setP_validValue_zero_noException() throws Exception {
        PDSeedValueMDP instance = new PDSeedValueMDP();
        Assertions.assertDoesNotThrow(() -> instance.setP(0));
    }

    @Test
    void setP_validValue_three_noException() throws Exception {
        PDSeedValueMDP instance = new PDSeedValueMDP();
        Assertions.assertDoesNotThrow(() -> instance.setP(3));
    }

    @Test
    void setP_validValue_one_noException() throws Exception {
        PDSeedValueMDP instance = new PDSeedValueMDP();
        Assertions.assertDoesNotThrow(() -> instance.setP(1));
    }
}