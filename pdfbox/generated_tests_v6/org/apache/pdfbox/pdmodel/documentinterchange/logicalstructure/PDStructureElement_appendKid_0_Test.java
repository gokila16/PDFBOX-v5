package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSInteger;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDStructureElement_appendKid_0_Test {

    private final PDStructureElement instance = new PDStructureElement("Test", null);

    @Test
    public void appendKid_validMcid() throws Exception {
        Assertions.assertDoesNotThrow(() -> instance.appendKid(5));
    }

    @Test
    public void appendKid_negativeMcid() throws Exception {
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.appendKid(-1));
    }

    @Test
    public void appendKid_zeroMcid() throws Exception {
        Assertions.assertDoesNotThrow(() -> instance.appendKid(0));
    }
}