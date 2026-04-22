package org.apache.pdfbox.pdmodel.interactive.pagenavigation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.pagenavigation.PDThread;
import org.apache.pdfbox.pdmodel.interactive.pagenavigation.PDThreadBead;

public class PDThread_setFirstBead_Test {

    @Test
    void setFirstBeadWithNonNullBead() throws Exception {
        // Setup:
        PDThread instance = new PDThread();
        PDThreadBead bead = new PDThreadBead();

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.setFirstBead(bead));
    }

    @Test
    void setFirstBeadWithNullBead() throws Exception {
        // Setup:
        PDThread instance = new PDThread();

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.setFirstBead((PDThreadBead) null));
    }
}